package br.edu.ifsuldeminas.caderno_notas.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.edu.ifsuldeminas.caderno_notas.model.Nota;

public interface NotaRepository extends JpaRepository<Nota, Long> {
}
