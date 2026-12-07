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

import br.edu.ifsuldeminas.caderno_notas.model.Usuario;
import br.edu.ifsuldeminas.caderno_notas.repository.UsuarioRepository;
import jakarta.validation.Valid;

//CRUD dos usuários

@RestController
@RequestMapping("/usuarios")
public class UsuarioController {

    private final UsuarioRepository usuarioRepository;

    // Injeção de dependência: o Spring entrega o repository pronto
    public UsuarioController(UsuarioRepository usuarioRepository) {
        this.usuarioRepository = usuarioRepository;
    }

    // POST 
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Usuario criar(@Valid @RequestBody Usuario usuario) {
        usuario.setId(null);                       // garante que é um registro novo
        return usuarioRepository.save(usuario);
    }

    // GET 
    @GetMapping
    public List<Usuario> listar() {
        return usuarioRepository.findAll();
    }

    // GET 
    @GetMapping("/{id}")
    public Usuario buscar(@PathVariable("id") Long id) {
        return usuarioRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Usuário não encontrado"));
    }

    // PUT 
    @PutMapping("/{id}")
    public Usuario atualizar(@PathVariable("id") Long id, @Valid @RequestBody Usuario dados) {
        Usuario usuario = buscar(id);              // 404 se não existir
        usuario.setUsername(dados.getUsername());
        usuario.setSenha(dados.getSenha());
        usuario.setAdmin(dados.getAdmin());
        return usuarioRepository.save(usuario);
    }

    // DELETE 
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void excluir(@PathVariable("id") Long id) {
        usuarioRepository.delete(buscar(id));
    }
}
