package br.edu.ifsuldeminas.caderno_notas.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

import br.edu.ifsuldeminas.caderno_notas.model.Caderno;
import br.edu.ifsuldeminas.caderno_notas.model.Nota;
import br.edu.ifsuldeminas.caderno_notas.repository.CadernoRepository;
import br.edu.ifsuldeminas.caderno_notas.repository.NotaRepository;
import jakarta.validation.Valid;

//CRUD de notas

@RestController
@RequestMapping("/notas")
public class NotaController {

    private final NotaRepository notaRepository;
    private final CadernoRepository cadernoRepository;

    public NotaController(NotaRepository notaRepository, CadernoRepository cadernoRepository) {
        this.notaRepository = notaRepository;
        this.cadernoRepository = cadernoRepository;
    }

    // POST 
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Nota criar(@Valid @RequestBody Nota nota) {
        nota.setId(null);
        nota.setCaderno(buscarCaderno(nota.getCaderno()));
        return notaRepository.save(nota);
    }

    // GET 
    @GetMapping
    public List<Nota> listar() {
        return notaRepository.findAll();
    }

    // GET 
    @GetMapping("/{id}")
    public Nota buscar(@PathVariable("id") Long id) {
        return notaRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Nota não encontrada"));
    }

    // PUT 
    @PutMapping("/{id}")
    public Nota atualizar(@PathVariable("id") Long id, @Valid @RequestBody Nota dados) {
        Nota nota = buscar(id);
        nota.setTitulo(dados.getTitulo());
        nota.setConteudo(dados.getConteudo());
        nota.setCaderno(buscarCaderno(dados.getCaderno()));
        return notaRepository.save(nota);
    }

    // DELETE 
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable("id") Long id) {
        notaRepository.delete(buscar(id));
    }

    // Troca o {"id": 1} do JSON pelo caderno completo do banco; 400 se ele não existir
    private Caderno buscarCaderno(Caderno caderno) {
        if (caderno.getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe o id do caderno");
        }
        return cadernoRepository.findById(caderno.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Caderno não encontrado"));
    }
}
