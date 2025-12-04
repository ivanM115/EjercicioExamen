package com.example.ejerciciosmacia;

import java.io.Serializable;

public class Entrenamiento implements Serializable {
    public String nombre;
    public int imagenId;
    public String descripcion;

    public Entrenamiento(String nombre, int imagenId, String descripcion) {
        this.nombre = nombre;
        this.imagenId = imagenId;
        this.descripcion = descripcion;
    }
}



