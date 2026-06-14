package com.example.a1034_24_1_mateus_boni.adapter;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.a1034_24_1_mateus_boni.R;
import com.example.a1034_24_1_mateus_boni.model.Tutorial;
import com.google.android.material.chip.Chip;

import java.util.List;

public class TutorialAdapter extends RecyclerView.Adapter<TutorialAdapter.TutorialViewHolder> {

    private List<Tutorial> tutoriais;
    private OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(Tutorial tutorial);
    }

    public TutorialAdapter(List<Tutorial> tutoriais, OnItemClickListener listener) {
        this.tutoriais = tutoriais;
        this.listener = listener;
    }

    @NonNull
    @Override
    public TutorialViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_tutorial, parent, false);
        return new TutorialViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TutorialViewHolder holder, int position) {
        Tutorial tutorial = tutoriais.get(position);
        holder.tvTitulo.setText(tutorial.getTitulo());
        holder.tvCategoria.setText(tutorial.getCategoria());
        holder.chipDificuldade.setText(tutorial.getNivelDificuldade());

        holder.itemView.setOnClickListener(v -> {
            if (listener != null) {
                listener.onItemClick(tutorial);
            }
        });
    }

    @Override
    public int getItemCount() {
        return tutoriais != null ? tutoriais.size() : 0;
    }

    public void atualizarLista(List<Tutorial> novaLista) {
        this.tutoriais = novaLista;
        notifyDataSetChanged();
    }

    static class TutorialViewHolder extends RecyclerView.ViewHolder {
        TextView tvTitulo;
        TextView tvCategoria;
        Chip chipDificuldade;

        public TutorialViewHolder(@NonNull View itemView) {
            super(itemView);
            tvTitulo = itemView.findViewById(R.id.tvTitulo);
            tvCategoria = itemView.findViewById(R.id.tvCategoria);
            chipDificuldade = itemView.findViewById(R.id.chipDificuldade);
        }
    }
}
