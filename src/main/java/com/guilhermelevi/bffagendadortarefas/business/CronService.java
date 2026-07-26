package com.guilhermelevi.bffagendadortarefas.business;

import com.guilhermelevi.bffagendadortarefas.business.dto.in.LoginDTORequest;
import com.guilhermelevi.bffagendadortarefas.business.dto.out.TarefaDTOResponse;
import com.guilhermelevi.bffagendadortarefas.business.enums.StatusNotificacaoEnum;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CronService {

    @Value("$usuario.email}")
    private String email;
    @Value("${usuario.senha")
    private String senha;


    private final TarefaService tarefaService;
    private final EmailService emailService;
    private final UsuarioService usuarioService;

    @Scheduled(cron = "${cron.horario}")

    public void buscaTarefasProximaHora() {

        String token = login(converterParaRequestDTO());
        log.info("Iniciada a busca de tarefas");
        LocalDateTime horaFutura = LocalDateTime.now().plusHours(1);
        LocalDateTime horaFuturaMaisCinco = LocalDateTime.now().plusHours(1).plusMinutes(5);

        List<TarefaDTOResponse> listaDeTarefa = tarefaService.buscaTarefasAgendadasPorPeriodo(horaFutura,
                horaFuturaMaisCinco,
                token);
        log.info("Tarefas encontradas " + listaDeTarefa);
        listaDeTarefa.forEach(tarefa -> {
            emailService.enviaEmail(tarefa);
            log.info("Email enviado para usuario" + tarefa.getEmailUsuario());
            tarefaService.alteraStatus(StatusNotificacaoEnum.NOTIFICADO, tarefa.getId(), token);
            log.info("Finalizada a busca e notificação de tarefas");

        });
    }

    public String login(LoginDTORequest login) {
        return usuarioService.loginUsuario(login);
    }

    public LoginDTORequest converterParaRequestDTO() {
        return LoginDTORequest.builder()
                .email(email)
                .senha(senha)
                .build();
    }


}
