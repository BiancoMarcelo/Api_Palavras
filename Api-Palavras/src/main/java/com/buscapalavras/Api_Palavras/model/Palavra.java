package com.buscapalavras.Api_Palavras.model;


import jakarta.persistence.*;

import java.util.HashSet;
import java.util.Set;

@Entity
public class Palavra {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private Long id;
    private String termo;

    @ManyToMany (mappedBy = "palavras")
    private Set<Etiqueta> etiquetas = new HashSet<>();

    public Palavra (){

    }

    public Palavra(Long id, String termo, Set<Etiqueta> etiquetas) {
        this.id = id;
        this.termo = termo;
        this.etiquetas = etiquetas;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTermo() {
        return termo;
    }

    public void setTermo(String termo) {
        this.termo = termo;
    }

    public Set<Etiqueta> getEtiquetas() {
        return etiquetas;
    }

    public void setEtiquetas(Set<Etiqueta> etiquetas) {
        this.etiquetas = etiquetas;
    }
}
