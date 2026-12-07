package br.edu.ifsuldeminas.caderno_notas.model;

import com.fasterxml.jackson.annotation.JsonProperty;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;


 //Entidade Usuario
 
@Entity
public class Usuario {

    @Id                                                     
    @GeneratedValue(strategy = GenerationType.IDENTITY)     
    private Long id;

    @NotBlank(message = "o username é obrigatório")
    @Size(min = 3, max = 45, message = "o username deve ter entre 3 e 45 caracteres")
    @Column(unique = true, length = 45)                    
    private String username;

    @NotBlank(message = "a senha é obrigatória")
    @Size(min = 8, max = 100, message = "a senha deve ter entre 8 e 100 caracteres")
    @Column(length = 100)
    @JsonProperty(access = JsonProperty.Access.WRITE_ONLY)    private String senha;

    private Boolean admin = false;                          

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getSenha() {
        return senha;
    }

    public void setSenha(String senha) {
        this.senha = senha;
    }

    public Boolean getAdmin() {
        return admin;
    }

    public void setAdmin(Boolean admin) {
        this.admin = admin;
    }
}
