package com.guilhermelevi.bffagendadortarefas.business;


import com.guilhermelevi.bffagendadortarefas.business.dto.in.TarefaDTORequest;
import com.guilhermelevi.bffagendadortarefas.business.dto.out.TarefaDTOResponse;
import com.guilhermelevi.bffagendadortarefas.business.enums.StatusNotificacaoEnum;
import com.guilhermelevi.bffagendadortarefas.infrastructure.client.TarefasClient;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@AllArgsConstructor
@Service
public class TarefaService {

    private final TarefasClient tarefasClient;

    public TarefaDTOResponse gravarTarefa(String token, TarefaDTORequest tarefasDTO) {
        return tarefasClient.gravarTarefas(token, tarefasDTO);
    }

    public List<TarefaDTOResponse> buscaTarefasAgendadasPorPeriodo(LocalDateTime dataInicial
            , LocalDateTime dataFinal, String token) {
        return tarefasClient.buscaListaDeTarefaPorPeriodo(dataInicial, dataFinal, token);
    }

    public List<TarefaDTOResponse> buscaTarefasPorEmail(String token) {
        return tarefasClient.buscaTarefaPorEmail(token);
    }

    public void deletaTarefaPorId(String id, String token) {
        tarefasClient.deletaTarefaPorId(id, token);
    }

    public TarefaDTOResponse alteraStatus(StatusNotificacaoEnum status, String id, String token) {
        return tarefasClient.alteraStatusDeNotificacao(status, id, token);
    }

    public TarefaDTOResponse updateDeTarefas(TarefaDTORequest tarefaDTO, String id, String token) {
        return tarefasClient.updateTarefas(tarefaDTO, id, token);
    }

}
