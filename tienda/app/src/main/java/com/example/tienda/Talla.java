package com.example.tienda;

public class Talla {
    private int idTalla;
    private String nombreTalla;

    public Talla(int idTalla, String nombreTalla) {
        this.idTalla = idTalla;
        this.nombreTalla = nombreTalla;
    }

    public int getIdTalla() {
        return idTalla;
    }

    public void setIdTalla(int idTalla) {
        this.idTalla = idTalla;
    }

    public String getNombreTalla() {
        return nombreTalla;
    }

    public void setNombreTalla(String nombreTalla) {
        this.nombreTalla = nombreTalla;
    }

    @Override
    public String toString() {
        return nombreTalla;
    }
}
