package br.com.rodrigo.projeto.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.rodrigo.projeto.entity.UsuarioEntity;

public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Long> {

}
