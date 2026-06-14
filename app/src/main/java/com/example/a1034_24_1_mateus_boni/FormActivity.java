package com.example.a1034_24_1_mateus_boni;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.a1034_24_1_mateus_boni.data.TutorialRepository;
import com.example.a1034_24_1_mateus_boni.model.Tutorial;
import com.google.android.material.textfield.TextInputEditText;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class FormActivity extends AppCompatActivity {

    private TextInputEditText etTitulo, etDescricao, etData;
    private Spinner spinnerCategoria;
    private RadioGroup rgDificuldade;
    private RadioButton rbIniciante, rbIntermediario, rbAvancado;
    private Button btnSalvar, btnExcluir;

    private TutorialRepository repository;
    private Tutorial tutorialEmEdicao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_form);

        repository = new TutorialRepository(this);

        // Binding das Views
        etTitulo = findViewById(R.id.etTitulo);
        etDescricao = findViewById(R.id.etDescricao);
        etData = findViewById(R.id.etData);
        spinnerCategoria = findViewById(R.id.spinnerCategoria);
        rgDificuldade = findViewById(R.id.rgDificuldade);
        rbIniciante = findViewById(R.id.rbIniciante);
        rbIntermediario = findViewById(R.id.rbIntermediario);
        rbAvancado = findViewById(R.id.rbAvancado);
        btnSalvar = findViewById(R.id.btnSalvar);
        btnExcluir = findViewById(R.id.btnExcluir);

        configurarSpinner();

        // Configuração de Data Atual Automática
        String dataAtual = new SimpleDateFormat("dd/MM/yyyy", Locale.getDefault()).format(new Date());
        etData.setText(dataAtual);

        // Verifica se é Edição
        if (getIntent().hasExtra("TUTORIAL_EDITAR")) {
            tutorialEmEdicao = (Tutorial) getIntent().getSerializableExtra("TUTORIAL_EDITAR");
            preencherCamposParaEdicao();
        }

        btnSalvar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                salvarTutorial();
            }
        });

        btnExcluir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (tutorialEmEdicao != null) {
                    repository.excluirTutorial(tutorialEmEdicao.getId());
                    Toast.makeText(FormActivity.this, "Tutorial excluído", Toast.LENGTH_SHORT).show();
                    finish();
                }
            }
        });
    }

    private void configurarSpinner() {
        String[] categorias = {"Programação", "Redes", "Design", "Banco de Dados", "Outros"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, categorias);
        spinnerCategoria.setAdapter(adapter);
    }

    private void preencherCamposParaEdicao() {
        if (tutorialEmEdicao != null) {
            etTitulo.setText(tutorialEmEdicao.getTitulo());
            etDescricao.setText(tutorialEmEdicao.getDescricao());
            etData.setText(tutorialEmEdicao.getDataCadastro());

            // Set Categoria
            ArrayAdapter<String> adapter = (ArrayAdapter<String>) spinnerCategoria.getAdapter();
            for (int i = 0; i < adapter.getCount(); i++) {
                if (adapter.getItem(i).equals(tutorialEmEdicao.getCategoria())) {
                    spinnerCategoria.setSelection(i);
                    break;
                }
            }

            // Set Nível
            String nivel = tutorialEmEdicao.getNivelDificuldade();
            if (nivel != null) {
                if (nivel.equals("Iniciante")) rbIniciante.setChecked(true);
                else if (nivel.equals("Intermediário")) rbIntermediario.setChecked(true);
                else if (nivel.equals("Avançado")) rbAvancado.setChecked(true);
            }

            btnExcluir.setVisibility(View.VISIBLE);
        }
    }

    private void salvarTutorial() {
        String titulo = etTitulo.getText().toString().trim();
        String descricao = etDescricao.getText().toString().trim();
        String data = etData.getText().toString().trim();
        String categoria = spinnerCategoria.getSelectedItem().toString();

        int selectedRadioId = rgDificuldade.getCheckedRadioButtonId();
        if (titulo.isEmpty() || descricao.isEmpty() || selectedRadioId == -1) {
            Toast.makeText(this, "Preencha todos os campos obrigatórios!", Toast.LENGTH_LONG).show();
            return;
        }

        RadioButton rbSelected = findViewById(selectedRadioId);
        String dificuldade = rbSelected.getText().toString();

        if (tutorialEmEdicao == null) {
            // Criar Novo
            Tutorial novo = new Tutorial(titulo, categoria, descricao, dificuldade, data);
            repository.salvarTutorial(novo);
            Toast.makeText(this, "Tutorial salvo com sucesso!", Toast.LENGTH_SHORT).show();
        } else {
            // Atualizar Existente
            tutorialEmEdicao.setTitulo(titulo);
            tutorialEmEdicao.setDescricao(descricao);
            tutorialEmEdicao.setCategoria(categoria);
            tutorialEmEdicao.setNivelDificuldade(dificuldade);
            tutorialEmEdicao.setDataCadastro(data);
            repository.atualizarTutorial(tutorialEmEdicao);
            Toast.makeText(this, "Tutorial atualizado!", Toast.LENGTH_SHORT).show();
        }

        finish();
    }
}
