package com.example.ejerciciosmacia;

import android.content.Context;
import android.view.*;
import android.widget.*;
import java.util.List;

public class EntrenamientoAdapter extends ArrayAdapter<Entrenamiento> {
    public EntrenamientoAdapter(Context context, List<Entrenamiento> entrenos) {
        super(context, 0, entrenos);
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        Entrenamiento e = getItem(position);
        if (convertView == null) {
            convertView = LayoutInflater.from(getContext())
                    .inflate(R.layout.list_item_entrenamiento, parent, false);
        }

        TextView nombre = convertView.findViewById(R.id.item_nombre);
        TextView descripcion = convertView.findViewById(R.id.item_descripcion);
        ImageView imagen = convertView.findViewById(R.id.item_imagen);

        nombre.setText(e.nombre);
        descripcion.setText(e.descripcion);
        imagen.setImageResource(e.imagenId);

        return convertView;
    }
}
