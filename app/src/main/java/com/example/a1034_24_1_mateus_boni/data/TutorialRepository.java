package com.example.a1034_24_1_mateus_boni.data;

import android.content.Context;
import android.content.SharedPreferences;

import com.example.a1034_24_1_mateus_boni.model.Tutorial;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class TutorialRepository {

    private static final String PREF_NAME = "TutorialPrefs";
    private static final String KEY_TUTORIAIS = "TutoriaisList";

    private SharedPreferences sharedPreferences;
    private Gson gson;

    public TutorialRepository(Context context) {
        sharedPreferences = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        gson = new Gson();
    }

    // CREATE
    public void salvarTutorial(Tutorial tutorial) {
        List<Tutorial> tutoriais = getTodosTutoriais();
        tutoriais.add(tutorial);
        salvarListaNoSharedPreferences(tutoriais);
    }

    // READ
    public List<Tutorial> getTodosTutoriais() {
        String json = sharedPreferences.getString(KEY_TUTORIAIS, null);
        if (json == null) {
            return new ArrayList<>();
        }
        Type type = new TypeToken<ArrayList<Tutorial>>() {}.getType();
        return gson.fromJson(json, type);
    }

    // UPDATE
    public void atualizarTutorial(Tutorial tutorialAtualizado) {
        List<Tutorial> tutoriais = getTodosTutoriais();
        for (int i = 0; i < tutoriais.size(); i++) {
            if (tutoriais.get(i).getId().equals(tutorialAtualizado.getId())) {
                tutoriais.set(i, tutorialAtualizado);
                break;
            }
        }
        salvarListaNoSharedPreferences(tutoriais);
    }

    // DELETE
    public void excluirTutorial(String id) {
        List<Tutorial> tutoriais = getTodosTutoriais();
        for (int i = 0; i < tutoriais.size(); i++) {
            if (tutoriais.get(i).getId().equals(id)) {
                tutoriais.remove(i);
                break;
            }
        }
        salvarListaNoSharedPreferences(tutoriais);
    }

    private void salvarListaNoSharedPreferences(List<Tutorial> tutoriais) {
        String json = gson.toJson(tutoriais);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString(KEY_TUTORIAIS, json);
        editor.apply();
    }
}
