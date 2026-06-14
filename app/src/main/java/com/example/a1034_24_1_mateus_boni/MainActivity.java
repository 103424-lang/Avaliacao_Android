package com.example.a1034_24_1_mateus_boni;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.a1034_24_1_mateus_boni.adapter.TutorialAdapter;
import com.example.a1034_24_1_mateus_boni.data.TutorialRepository;
import com.example.a1034_24_1_mateus_boni.model.Tutorial;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FloatingActionButton fabAdd;
    private TutorialAdapter adapter;
    private TutorialRepository repository;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        repository = new TutorialRepository(this);

        recyclerView = findViewById(R.id.recyclerView);
        fabAdd = findViewById(R.id.fabAdd);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        fabAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, FormActivity.class);
                startActivity(intent);
            }
        });
    }

    @Override
    protected void onResume() {
        super.onResume();
        carregarTutoriais();
    }

    private void carregarTutoriais() {
        List<Tutorial> lista = repository.getTodosTutoriais();
        if (adapter == null) {
            adapter = new TutorialAdapter(lista, new TutorialAdapter.OnItemClickListener() {
                @Override
                public void onItemClick(Tutorial tutorial) {
                    Intent intent = new Intent(MainActivity.this, FormActivity.class);
                    intent.putExtra("TUTORIAL_EDITAR", tutorial);
                    startActivity(intent);
                }
            });
            recyclerView.setAdapter(adapter);
        } else {
            adapter.atualizarLista(lista);
        }
    }
}