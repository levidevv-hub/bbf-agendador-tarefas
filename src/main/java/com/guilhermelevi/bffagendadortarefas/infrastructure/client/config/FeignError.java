package com.guilhermelevi.bffagendadortarefas.infrastructure.client.config;

import com.guilhermelevi.bffagendadortarefas.infrastructure.exceptions.BusinessException;
import com.guilhermelevi.bffagendadortarefas.infrastructure.exceptions.ConflitcException;
import com.guilhermelevi.bffagendadortarefas.infrastructure.exceptions.UnauthorizedException;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.web.client.ResourceAccessException;

public class FeignError implements ErrorDecoder {


    @Override
    public Exception decode(String methodKey, Response response) {
        switch (response.status()) {
            case 409:
                return  new ConflitcException("Erro atibuto ja existente");
            case 403:
                return new ResourceAccessException("Erro atributo não encontado");
            case 401:
                return new UnauthorizedException("Erro usuário não autorizado");
            default:
                return new BusinessException("Erro de servidor");
        }
    }
}
