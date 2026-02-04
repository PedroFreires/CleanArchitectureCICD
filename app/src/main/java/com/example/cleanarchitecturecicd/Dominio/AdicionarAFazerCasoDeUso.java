package com.example.cleanarchitecturecicd.Dominio;

public class AdicionarAFazerCasoDeUso {
    private final AFazerRepository aFazerRepository;
    public AdicionarAFazerCasoDeUso(AFazerRepository aFazerRepository) {
        this.aFazerRepository = aFazerRepository;
    }

    public void adicionarAFazer(String titulo) {
        AFazer novoAFazer = new AFazer(0, titulo, false);
        aFazerRepository.adicionar(novoAFazer);
    }
}
