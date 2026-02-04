package com.example.cleanarchitecturecicd.Dominio;

import java.util.List;

public interface AFazerRepository {
    void adicionar(AFazer aFazer);
    List<AFazer> pegarTodas();
}
