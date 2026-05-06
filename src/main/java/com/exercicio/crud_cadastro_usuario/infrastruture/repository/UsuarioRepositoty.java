package com.exercicio.crud_cadastro_usuario.infrastruture.repository;

import com.exercicio.crud_cadastro_usuario.infrastruture.entitys.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

public interface UsuarioRepositoty extends JpaRepository<Usuario, Integer> {

     Optional <Usuario> findByEmail(String email);

     @Transactional
     void deleteByEmail(String email);
}
