package br.edu.ifsuldeminas.caderno_notas.model;

import java.time.LocalDateTime;

import org.hibernate.annotations.OnDelete;
import org.hibernate.annotations.OnDeleteAction;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.PrePersist;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

//Entidade caderno

@Entity
public class Caderno {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "o nome é obrigatório")
    @Size(max = 45, message = "o nome deve ter no máximo 45 caracteres")
    @Column(length = 45)
    private String nome;

    @Size(max = 255, message = "a descrição deve ter no máximo 255 caracteres")
    private String descricao;

    @Column(updatable = false)                    
    private LocalDateTime dataCriacao;

    @NotNull(message = "o usuário é obrigatório, por exemplo: \"usuario\": {\"id\": 1}")
    @ManyToOne                                     
    @OnDelete(action = OnDeleteAction.CASCADE)     
    private Usuario usuario;

    @PrePersist                                  
    public void preencherDataCriacao() {
        dataCriacao = LocalDateTime.now();
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public Usuario getUsuario() {
        return usuario;
    }

    public void setUsuario(Usuario usuario) {
        this.usuario = usuario;
    }
}
