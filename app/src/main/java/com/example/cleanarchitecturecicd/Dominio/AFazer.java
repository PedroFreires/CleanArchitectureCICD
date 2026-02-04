package com.example.cleanarchitecturecicd.Dominio;

public class AFazer {
    private int id;
    private final String titulo;
    private final Boolean feito;

    public AFazer(int id, String titulo, boolean feito) {
        this.id = id;
        this.titulo = titulo;
        this.feito = false;
    }

    public int getId() {
        return id;
    }
    public String getTitulo() {
        return titulo;
    }
    public Boolean getFeito() {
        return feito;
    }
}