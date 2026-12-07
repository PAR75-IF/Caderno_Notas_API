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

// Entidade nota

@Entity
public class Nota {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "o título é obrigatório")
    @Size(max = 200, message = "o título deve ter no máximo 200 caracteres")
    @Column(length = 200)
    private String titulo;

    @Size(max = 1000, message = "o conteúdo deve ter no máximo 1000 caracteres")
    @Column(length = 1000)
    private String conteudo;

    @Column(updatable = false)                     
    private LocalDateTime dataCriacao;

    @NotNull(message = "o caderno é obrigatório, por exemplo: \"caderno\": {\"id\": 1}")
    @ManyToOne                                     
    @OnDelete(action = OnDeleteAction.CASCADE)     
    private Caderno caderno;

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

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getConteudo() {
        return conteudo;
    }

    public void setConteudo(String conteudo) {
        this.conteudo = conteudo;
    }

    public LocalDateTime getDataCriacao() {
        return dataCriacao;
    }

    public void setDataCriacao(LocalDateTime dataCriacao) {
        this.dataCriacao = dataCriacao;
    }

    public Caderno getCaderno() {
        return caderno;
    }

    public void setCaderno(Caderno caderno) {
        this.caderno = caderno;
    }
}
