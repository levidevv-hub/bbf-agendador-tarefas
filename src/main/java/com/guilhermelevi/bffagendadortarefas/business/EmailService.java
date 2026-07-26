package com.guilhermelevi.bffagendadortarefas.business;


import com.guilhermelevi.bffagendadortarefas.business.dto.out.TarefaDTOResponse;
import com.guilhermelevi.bffagendadortarefas.infrastructure.client.EmailClient;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@AllArgsConstructor
@Service
public class EmailService {

    private final EmailClient emailClient;

    public void enviaEmail(TarefaDTOResponse tarefaDTO) {
        emailClient.enviarEmail(tarefaDTO);
    }

}
