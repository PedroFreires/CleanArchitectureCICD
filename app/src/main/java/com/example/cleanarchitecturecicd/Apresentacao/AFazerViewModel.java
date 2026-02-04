package com.example.cleanarchitecturecicd.Apresentacao;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import com.example.cleanarchitecturecicd.Dominio.AFazer;
import com.example.cleanarchitecturecicd.Dominio.AdicionarAFazerCasoDeUso;

import java.util.ArrayList;
import java.util.List;

public class AFazerViewModel extends ViewModel {
    private final AdicionarAFazerCasoDeUso adicionarAFazerCasoDeUso;
    private final MutableLiveData<List<AFazer>> _aFazerLista = new MutableLiveData<>(new ArrayList<>());

    public AFazerViewModel(AdicionarAFazerCasoDeUso adicionarAFazerCasoDeUso) {
        this.adicionarAFazerCasoDeUso = adicionarAFazerCasoDeUso;
    }

    public LiveData<List<AFazer>> getAFazerLista() {
        return _aFazerLista;
    }
    public void adicionarTarefa(String titulo) {
        adicionarAFazerCasoDeUso.adicionarAFazer(titulo);

        List<AFazer> listaAtual = _aFazerLista.getValue();
        if (listaAtual != null) {
            listaAtual.add(new AFazer(listaAtual.size(), titulo, false));
            _aFazerLista.setValue(listaAtual);
        }
    }

    public void alternarTarefa(AFazer tarefa) {
        List<AFazer> listaAtual = _aFazerLista.getValue();
        if (listaAtual != null) {
            int index = listaAtual.indexOf(tarefa);
            if (index != -1) {

                AFazer tarefaAtualizada = new AFazer(
                        tarefa.getId(),
                        tarefa.getTitulo(),
                        !tarefa.getFeito()
                );
                listaAtual.set(index, tarefaAtualizada);
                _aFazerLista.setValue(listaAtual);
            }
        }
    }
}
