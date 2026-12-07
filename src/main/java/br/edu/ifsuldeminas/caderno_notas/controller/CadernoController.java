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
import br.edu.ifsuldeminas.caderno_notas.model.Usuario;
import br.edu.ifsuldeminas.caderno_notas.repository.CadernoRepository;
import br.edu.ifsuldeminas.caderno_notas.repository.UsuarioRepository;
import jakarta.validation.Valid;

//CRUD de cadernos

@RestController
@RequestMapping("/cadernos")
public class CadernoController {

    private final CadernoRepository cadernoRepository;
    private final UsuarioRepository usuarioRepository;

    public CadernoController(CadernoRepository cadernoRepository, UsuarioRepository usuarioRepository) {
        this.cadernoRepository = cadernoRepository;
        this.usuarioRepository = usuarioRepository;
    }

    // POST 
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Caderno criar(@Valid @RequestBody Caderno caderno) {
        caderno.setId(null);
        caderno.setUsuario(buscarUsuario(caderno.getUsuario()));
        return cadernoRepository.save(caderno);
    }

    // GET 
    @GetMapping
    public List<Caderno> listar() {
        return cadernoRepository.findAll();
    }

    // GET se não existir
    @GetMapping("/{id}")
    public Caderno buscar(@PathVariable("id") Long id) {
        return cadernoRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Caderno não encontrado"));
    }

    // PUT 
    @PutMapping("/{id}")
    public Caderno atualizar(@PathVariable("id") Long id, @Valid @RequestBody Caderno dados) {
        Caderno caderno = buscar(id);
        caderno.setNome(dados.getNome());
        caderno.setDescricao(dados.getDescricao());
        caderno.setUsuario(buscarUsuario(dados.getUsuario()));
        return cadernoRepository.save(caderno);
    }

    // DELETE 
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable("id") Long id) {
        cadernoRepository.delete(buscar(id));
    }

    // Troca o {"id": 1} do JSON pelo usuário completo do banco; 400 se ele não existir
    private Usuario buscarUsuario(Usuario usuario) {
        if (usuario.getId() == null) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Informe o id do usuário");
        }
        return usuarioRepository.findById(usuario.getId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST, "Usuário não encontrado"));
    }
}
