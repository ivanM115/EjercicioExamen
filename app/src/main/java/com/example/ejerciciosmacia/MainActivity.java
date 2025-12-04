package com.example.ejerciciosmacia;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.appcompat.widget.Toolbar;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

public class MainActivity extends AppCompatActivity implements ListFragment.OnEntrenamientoSelectedListener {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        if (findViewById(R.id.main_container) != null && savedInstanceState == null) {
            getSupportFragmentManager().beginTransaction()
                    .add(R.id.main_container, new ListFragment()).commit();
        } else if (findViewById(R.id.list_container) != null) {
            getSupportFragmentManager().beginTransaction()
                    .add(R.id.list_container, new ListFragment()).commit();
        }

    }

    public void onEntrenamientoSelected(Entrenamiento entrenamiento) {
        DetailFragment df = DetailFragment.newInstance(
                entrenamiento.nombre,
                entrenamiento.imagenId,
                entrenamiento.descripcion
        );

        if (findViewById(R.id.detail_container) != null) {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.detail_container, df).commit();
        } else {
            getSupportFragmentManager().beginTransaction()
                    .replace(R.id.main_container, df)
                    .addToBackStack(null).commit();
        }
    }

    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == R.id.action_add) {
            AddEntrenamientoDialog dialog = new AddEntrenamientoDialog();
            dialog.show(getSupportFragmentManager(), "AddEntrenamientoDialog");
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    public void agregarEntrenamiento(Entrenamiento nuevo) {
        Fragment f = getSupportFragmentManager().findFragmentById(
                findViewById(R.id.list_container) != null ? R.id.list_container : R.id.main_container
        );
        if (f instanceof ListFragment) {
            ((ListFragment) f).agregarEntrenamiento(nuevo);
        }
    }
}



