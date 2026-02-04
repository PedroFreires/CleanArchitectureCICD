package com.example.cleanarchitecturecicd.Dados;

import com.example.cleanarchitecturecicd.Dominio.AFazer;
import com.example.cleanarchitecturecicd.Dominio.AFazerRepository;

import java.util.ArrayList;
import java.util.List;

public class AFazerDadosRepository implements AFazerRepository {
    private final List<AFazer> aFazerLista = new ArrayList<>(); //em um app real essa lista seria subtituida por dados reais
    @Override
    public void adicionar(AFazer aFazer) {
        aFazerLista.add(aFazer);
    }

    @Override
    public List<AFazer> pegarTodas() {
        return aFazerLista;
    }
}
