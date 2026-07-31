package com.guilhermelevi.bffagendadortarefas.infrastructure.client;



import com.guilhermelevi.bffagendadortarefas.business.dto.in.TarefaDTORequest;
import com.guilhermelevi.bffagendadortarefas.business.dto.out.TarefaDTOResponse;
import com.guilhermelevi.bffagendadortarefas.business.enums.StatusNotificacaoEnum;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@FeignClient(name = "agendador-tarefas", url = "${agendador-tarefas.url}")
public interface TarefasClient {

    @PostMapping
    TarefaDTOResponse gravarTarefas(@RequestHeader("Authorization") String token,
                                    @RequestBody TarefaDTORequest tarefaDTO);

    @GetMapping("/eventos")
    List<TarefaDTOResponse> buscaListaDeTarefaPorPeriodo(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataInicial,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime dataFinal,
            @RequestHeader("Authorization") String token);

    @GetMapping
    List<TarefaDTOResponse> buscaTarefaPorEmail(@RequestHeader("Authorization") String token);


    @DeleteMapping
    void deletaTarefaPorId(@RequestParam("id") String id,
                           @RequestHeader("Authorization") String token);

    @PatchMapping
    TarefaDTOResponse alteraStatusDeNotificacao(
            @RequestParam("status") StatusNotificacaoEnum statusNotificacaoEnum,
            @RequestParam("id") String id,
            @RequestHeader("Authorization") String token);

    @PutMapping
    TarefaDTOResponse updateTarefas(@RequestBody TarefaDTORequest tarefaDTO,
                                    @RequestParam("id") String id,
                                    @RequestHeader("Authorization") String token);

}
