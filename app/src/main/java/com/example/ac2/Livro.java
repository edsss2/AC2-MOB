package com.example.ac2;

public class Livro {

    private String id;
    private String titulo;
    private String autor;
    private Genero genero;
    private StatusLeitura status;
    private Integer anoPublicacao;
    private Boolean isFavorito;

    public Livro(String autor, Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
        this.autor = autor;
    }

    public Livro(String id, String titulo, String autor, Genero genero, StatusLeitura status, Integer anoPublicacao, Boolean isFavorito) {
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.status = status;
        this.anoPublicacao = anoPublicacao;
        this.isFavorito = isFavorito;
    }

    public Livro() {
    }

    public String getAutor() {
        return autor;
    }

    public String getTitulo() {
        return titulo;
    }

    public Genero getGenero() {
        return genero;
    }

    public Boolean getFavorito() {
        return isFavorito;
    }

    public void setFavorito(Boolean favorito) {
        isFavorito = favorito;
    }

    public Integer getAnoPublicacao() {
        return anoPublicacao;
    }

    public void setAnoPublicacao(Integer anoPublicacao) {
        this.anoPublicacao = anoPublicacao;
    }

    public StatusLeitura getStatus() {
        return status;
    }

    public void setStatus(StatusLeitura status) {
        this.status = status;
    }

    public void setGenero(Genero genero) {
        this.genero = genero;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
