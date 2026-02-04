package com.example.cleanarchitecturecicd.Apresentacao.Adapters;

import android.graphics.Paint;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.cleanarchitecturecicd.Apresentacao.AFazerViewModel;
import com.example.cleanarchitecturecicd.Dominio.AFazer;
import com.example.cleanarchitecturecicd.R;

import java.util.List;

public class AFazerAdapter extends RecyclerView.Adapter<AFazerAdapter.ViewHolder> {

    private final List<AFazer> tarefas;
    private final AFazerViewModel viewModel;

    // Construtor para receber a lista e o ViewModel
    public AFazerAdapter(List<AFazer> tarefas, AFazerViewModel viewModel) {
        this.tarefas = tarefas;
        this.viewModel = viewModel;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_tarefa, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        AFazer tarefa = tarefas.get(position);

        holder.textTitulo.setText(tarefa.getTitulo());
        holder.checkBox.setChecked(tarefa.getFeito());

        // Lógica item feito
        atualizarEstiloTexto(holder.textTitulo, tarefa.getFeito());

        holder.checkBox.setOnClickListener(v -> {
            viewModel.alternarTarefa(tarefa);
            notifyItemChanged(position);
        });
    }

    @Override
    public int getItemCount() {
        return tarefas.size();
    }

    private void atualizarEstiloTexto(TextView textView, boolean feito) {
        if (feito) {
            textView.setPaintFlags(textView.getPaintFlags() | Paint.STRIKE_THRU_TEXT_FLAG);
        } else {
            textView.setPaintFlags(textView.getPaintFlags() & (~Paint.STRIKE_THRU_TEXT_FLAG));
        }
    }

    // Classe ViewHolder que segura os componentes do XML
    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView textTitulo;
        CheckBox checkBox;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            textTitulo = itemView.findViewById(R.id.text_titulo);
            checkBox = itemView.findViewById(R.id.check_feito);
        }
    }
}