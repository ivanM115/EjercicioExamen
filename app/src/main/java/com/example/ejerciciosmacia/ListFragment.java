package com.example.ejerciciosmacia;

import android.os.Bundle;
import android.view.*;
import android.widget.*;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;

import java.util.ArrayList;
import java.util.Arrays;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import java.util.ArrayList;

public class ListFragment extends Fragment {
    private ArrayList<Entrenamiento> lista;
    private EntrenamientoAdapter adapter;
    private ListView listView;

    public interface OnEntrenamientoSelectedListener {
        void onEntrenamientoSelected(Entrenamiento entrenamiento);
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_list, container, false);
        listView = v.findViewById(R.id.listview_entrenamientos);

        lista = new ArrayList<>();
        lista.add(new Entrenamiento("Extremitats a Tope", R.drawable.extremitats,
                "3 flexions a terra, 10 inclinacions d’un costat, 5 llançis de bola."));
        lista.add(new Entrenamiento("Agonia Màxima", R.drawable.agonia,
                "Circuit intens amb peses, salts i repeticions fins al límit."));
        lista.add(new Entrenamiento("Entrenament especial", R.drawable.especial,
                "Moviments de ioga, estiraments i respiració guiada per relaxar el cos."));
        lista.add(new Entrenamiento("Força i longitud", R.drawable.fuerza,
                "Curses curtes, exercicis de resistència i entrenament de velocitat."));

        adapter = new EntrenamientoAdapter(getActivity(), lista);
        listView.setAdapter(adapter);

        listView.setOnItemClickListener((parent, view, position, id) -> {
            Entrenamiento seleccionado = lista.get(position);
            ((OnEntrenamientoSelectedListener) getActivity()).onEntrenamientoSelected(seleccionado);
        });

        return v;
    }

    public void agregarEntrenamiento(Entrenamiento nuevo) {
        lista.add(nuevo);
        adapter.notifyDataSetChanged();
    }
}





