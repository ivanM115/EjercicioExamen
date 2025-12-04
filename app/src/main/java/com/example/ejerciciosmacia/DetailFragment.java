package com.example.ejerciciosmacia;

import android.os.Bundle;
import android.view.*;
import android.widget.*;
import androidx.fragment.app.Fragment;

public class DetailFragment extends Fragment {
    public static DetailFragment newInstance(String nombre, int imagenId, String descripcion) {
        DetailFragment f = new DetailFragment();
        Bundle args = new Bundle();
        args.putString("nombre", nombre);
        args.putInt("imagenId", imagenId);
        args.putString("descripcion", descripcion);
        f.setArguments(args);
        return f;
    }

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_detail, container, false);

        TextView txtNombre = v.findViewById(R.id.detalle_nombre);
        ImageView img = v.findViewById(R.id.detalle_img);
        TextView txtDesc = v.findViewById(R.id.detalle_descripcion);

        txtNombre.setText(getArguments().getString("nombre"));
        img.setImageResource(getArguments().getInt("imagenId"));
        txtDesc.setText(getArguments().getString("descripcion"));

        return v;
    }
}
