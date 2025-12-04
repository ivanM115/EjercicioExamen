package com.example.ejerciciosmacia;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.DialogFragment;

public class AddEntrenamientoDialog extends DialogFragment {
    private EditText nombreInput, descripcionInput;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.dialog_add_entrenamiento, container, false);

        nombreInput = v.findViewById(R.id.input_nombre);
        descripcionInput = v.findViewById(R.id.input_descripcion);

        Button cancelar = v.findViewById(R.id.btn_cancelar);
        Button guardar = v.findViewById(R.id.btn_guardar);

        cancelar.setOnClickListener(view -> dismiss());

        guardar.setOnClickListener(view -> {
            String nombre = nombreInput.getText().toString();
            String descripcion = descripcionInput.getText().toString();

            Entrenamiento nuevo = new Entrenamiento(nombre, R.drawable.fuerza, descripcion);

            if (getActivity() instanceof MainActivity) {
                ((MainActivity) getActivity()).agregarEntrenamiento(nuevo);
            }

            dismiss();
        });

        return v;
    }
}

