package br.edu.ifsuldeminas.caderno_notas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifsuldeminas.caderno_notas.model.Usuario;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
}
