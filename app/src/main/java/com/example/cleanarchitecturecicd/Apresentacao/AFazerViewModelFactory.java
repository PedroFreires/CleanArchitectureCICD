package com.example.cleanarchitecturecicd.Apresentacao;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import com.example.cleanarchitecturecicd.Dominio.AdicionarAFazerCasoDeUso;

public class AFazerViewModelFactory implements ViewModelProvider.Factory {
    private final AdicionarAFazerCasoDeUso casoDeUso;

    public AFazerViewModelFactory(AdicionarAFazerCasoDeUso casoDeUso) {
        this.casoDeUso = casoDeUso;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(AFazerViewModel.class)) {
            return (T) new AFazerViewModel(casoDeUso);
        }
        throw new IllegalArgumentException("Classe ViewModel desconhecida");
    }
}
