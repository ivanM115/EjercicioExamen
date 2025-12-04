package com.example.ejerciciosmacia;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;

public class EntrenamientoViewModel extends ViewModel {
    private final ArrayList<Entrenamiento> lista = new ArrayList<>();
    private final MutableLiveData<ArrayList<Entrenamiento>> entrenamientos = new MutableLiveData<>();

    public EntrenamientoViewModel() {
        // Lista inicial
        lista.add(new Entrenamiento("Extremitats a Tope", R.drawable.extremitats,
                "3 flexions a terra, 10 inclinacions d’un costat, 5 llançis de bola."));
        lista.add(new Entrenamiento("Agonia Màxima", R.drawable.agonia,
                "Circuit intens amb peses, salts i repeticions fins al límit."));
        lista.add(new Entrenamiento("Entrenament especial", R.drawable.especial,
                "Moviments de ioga, estiraments i respiració guiada per relaxar el cos."));
        lista.add(new Entrenamiento("Força i longitud", R.drawable.fuerza,
                "Curses curtes, exercicis de resistència i entrenament de velocitat."));
        entrenamientos.setValue(lista);
    }

    public LiveData<ArrayList<Entrenamiento>> getEntrenamientos() {
        return entrenamientos;
    }

    public void agregarEntrenamiento(Entrenamiento nuevo) {
        lista.add(nuevo);
        entrenamientos.setValue(lista);
    }
}

