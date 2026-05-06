package com.exercicio.crud_cadastro_usuario.business;

import com.exercicio.crud_cadastro_usuario.infrastruture.entitys.Usuario;
import com.exercicio.crud_cadastro_usuario.infrastruture.repository.UsuarioRepositoty;
import org.springframework.stereotype.Service;

@Service
public class UsuarioService {

    private final UsuarioRepositoty repositoty;

    public UsuarioService(UsuarioRepositoty repositoty) {
        this.repositoty = repositoty;
    }

    public void salvarUsuario(Usuario usuario) {
        repositoty.saveAndFlush(usuario);
    }

    public Usuario buscarUsuarioPorEmail(String email) {
        return repositoty.findByEmail(email).orElseThrow(
                () -> new RuntimeException("email não encontrado")
        );
    }

    public void deletarUsuarioPorEmail(String email) {
        repositoty.deleteByEmail(email);
    }


    // Fazer DeBug para estudar melhor
    public void atualizarUsuarioPorId(Integer id, Usuario usuario) {
        Usuario ususarioEntity = repositoty.findById(id).orElseThrow(
                () -> new RuntimeException("Usuario não encontrado")
        );
        Usuario usuarioAtualizado = Usuario.builder()
                .email(usuario.getEmail() != null ? usuario.getEmail() : ususarioEntity.getEmail())
                .nome(usuario.getNome() != null ? usuario.getNome() : ususarioEntity.getNome())
                .id(ususarioEntity.getId())
                .build();

        repositoty.saveAndFlush(usuarioAtualizado);
    }
}
