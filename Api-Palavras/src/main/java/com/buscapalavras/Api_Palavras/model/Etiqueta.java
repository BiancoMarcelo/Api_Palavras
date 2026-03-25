package com.buscapalavras.Api_Palavras.model;
import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.HashSet;
import java.util.Set;

@Entity
public class Etiqueta {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String nome;

    @JsonIgnore
    @ManyToMany
    @JoinTable(
            name = "palavra_etiqueta",
            joinColumns = @JoinColumn(name = "etiqueta_id"),
            inverseJoinColumns = @JoinColumn(name = "palavra_id")
    )
    private Set<Palavra> palavras;

    public Etiqueta (){

    }

    public Etiqueta(Long id, String termo, Set<Palavra> palavras) {
        this.id = id;
        this.nome = termo;
        this.palavras = palavras;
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

    public Set<Palavra> getPalavras() {
        return palavras;
    }

    public void setPalavras(Set<Palavra> palavras) {
        this.palavras = palavras;
    }
}
