package com.example.a1034_24_1_mateus_boni.model;

import java.io.Serializable;
import java.util.UUID;

public class Tutorial implements Serializable {
    private String id;
    private String titulo;
    private String categoria;
    private String descricao;
    private String nivelDificuldade;
    private String dataCadastro;

    public Tutorial() {
        this.id = UUID.randomUUID().toString(); // Gera ID único automaticamente
    }

    public Tutorial(String titulo, String categoria, String descricao, String nivelDificuldade, String dataCadastro) {
        this.id = UUID.randomUUID().toString();
        this.titulo = titulo;
        this.categoria = categoria;
        this.descricao = descricao;
        this.nivelDificuldade = nivelDificuldade;
        this.dataCadastro = dataCadastro;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public String getNivelDificuldade() {
        return nivelDificuldade;
    }

    public void setNivelDificuldade(String nivelDificuldade) {
        this.nivelDificuldade = nivelDificuldade;
    }

    public String getDataCadastro() {
        return dataCadastro;
    }

    public void setDataCadastro(String dataCadastro) {
        this.dataCadastro = dataCadastro;
    }
}
