package br.edu.ifsuldeminas.caderno_notas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifsuldeminas.caderno_notas.model.Caderno;

public interface CadernoRepository extends JpaRepository<Caderno, Long> {
}
