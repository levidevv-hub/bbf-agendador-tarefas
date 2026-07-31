package com.guilhermelevi.bffagendadortarefas.business;


import com.guilhermelevi.bffagendadortarefas.business.dto.in.EnderecoDTORequest;
import com.guilhermelevi.bffagendadortarefas.business.dto.in.LoginDTORequest;
import com.guilhermelevi.bffagendadortarefas.business.dto.in.TelefoneDTORequest;
import com.guilhermelevi.bffagendadortarefas.business.dto.in.UsuarioDTORequest;
import com.guilhermelevi.bffagendadortarefas.business.dto.out.EnderecoDTOResponse;
import com.guilhermelevi.bffagendadortarefas.business.dto.out.TelefoneDTOResponse;
import com.guilhermelevi.bffagendadortarefas.business.dto.out.UsuarioDTOResponse;
import com.guilhermelevi.bffagendadortarefas.infrastructure.client.UsuarioClient;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@AllArgsConstructor
public class UsuarioService {

    private final UsuarioClient usuarioClient;

    public UsuarioDTOResponse salvarUsuario(UsuarioDTORequest usuarioDTO) {
        return usuarioClient.salvarUsuario(usuarioDTO);
    }

    public String loginUsuario(LoginDTORequest usuarioDTO) {
        return usuarioClient.login(usuarioDTO);
    }

    public UsuarioDTOResponse buscarUsuarioPorEmail(String email, String token) {
        return usuarioClient.buscaUsuarioPorEmail(email, token);
    }

    public void deletaUsuarioPorEmail(String email, String token) {
        usuarioClient.deletarUsuarioPorEmail(email, token);
    }

   public UsuarioDTOResponse atualizaDadosUsuario(String token, UsuarioDTORequest usuarioDTO) {
        return usuarioClient.atualizaDadosUsuario(usuarioDTO, token);
   }

   public EnderecoDTOResponse atualizaEndereco(Long idEndereco, EnderecoDTORequest enderecoDTO, String token   ) {
       return usuarioClient.atualizarDadosEndereco(enderecoDTO, idEndereco, token);
   }

   public TelefoneDTOResponse atualizaTelefone(Long idTelefone, TelefoneDTORequest telefoneDTO, String token) {
        return usuarioClient.atualizarDadosTelefone(telefoneDTO, idTelefone, token);
   }

   public EnderecoDTOResponse cadastroEndereco(String token, EnderecoDTORequest enderecoDTO) {
        return  usuarioClient.cadastraEndereco(enderecoDTO, token);
   }

   public TelefoneDTOResponse cadastroTelefone(String token, TelefoneDTORequest telefoneDTO) {
        return usuarioClient.cadastraTelefone(telefoneDTO, token);
   }

}
