package com.example.cleanarchitecturecicd.ui.screens;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import com.example.cleanarchitecturecicd.Apresentacao.AFazerViewModel;
import com.example.cleanarchitecturecicd.R;

public class AFazerTela extends AppCompatActivity {
    private AFazerViewModel viewModel;
    private EditText editarTarefa;
    private Button btnAdicionar;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.tela_a_fazer);

        editarTarefa = findViewById(R.id.edit_tarefa);
        btnAdicionar = findViewById(R.id.btn_adicionar);

        btnAdicionar.setOnClickListener(v -> {
            String titulo = editarTarefa.getText().toString();
            if (!titulo.isEmpty()) {
                viewModel.adicionarTarefa(titulo);
                editarTarefa.setText("");
            }
        });
    }
}
