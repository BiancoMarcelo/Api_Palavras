package com.buscapalavras.Api_Palavras.dto;

import java.util.List;

public class EtiquetaDTO {
    private Long id;
    private String nome;
    private List<String> palavras;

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

    public List<String> getPalavras() {
        return palavras;
    }

    public void setPalavras(List<String> palavras) {
        this.palavras = palavras;
    }
}
