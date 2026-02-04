package com.example.cleanarchitecturecicd;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cleanarchitecturecicd.Apresentacao.AFazerViewModel;
import com.example.cleanarchitecturecicd.Apresentacao.AFazerViewModelFactory;
import com.example.cleanarchitecturecicd.Apresentacao.Adapters.AFazerAdapter;
import com.example.cleanarchitecturecicd.Dados.AFazerDadosRepository;
import com.example.cleanarchitecturecicd.Dominio.AFazer;
import com.example.cleanarchitecturecicd.Dominio.AdicionarAFazerCasoDeUso;
import com.example.cleanarchitecturecicd.ui.screens.AFazerTela;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private AFazerViewModel viewModel;
    private AFazerAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.tela_a_fazer);

        AFazerDadosRepository repository = new AFazerDadosRepository();
        AdicionarAFazerCasoDeUso casoDeUso = new AdicionarAFazerCasoDeUso(repository);

        AFazerViewModelFactory factory = new AFazerViewModelFactory(casoDeUso);

        viewModel = new ViewModelProvider(this, factory).get(AFazerViewModel.class);

        setupUI();
        setupObservers();

    }
    private void setupUI() {
        EditText input = findViewById(R.id.edit_tarefa);
        Button btnAdd = findViewById(R.id.btn_adicionar);
        RecyclerView recyclerView = findViewById(R.id.recycler_tarefas);

        List<AFazer> listaInicial = viewModel.getAFazerLista().getValue();
        adapter = new AFazerAdapter(listaInicial, viewModel);

        recyclerView.setAdapter(adapter);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        btnAdd.setOnClickListener(v -> {
            String titulo = input.getText().toString();
            if (!titulo.isEmpty()) {
                viewModel.adicionarTarefa(input.getText().toString());
                input.setText("");// Limpa o campo
                adapter.notifyDataSetChanged();// Avisa a lista para atualizar
            }
        });
    }
    private void setupObservers() {
        // Sempre que a lista no ViewModel mudar
        viewModel.getAFazerLista().observe(this, novasTarefas -> {
            if (adapter != null) {
                adapter.notifyDataSetChanged(); // A lista atualiza sozinha
            }
        });
    }
}