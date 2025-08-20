package com.example.tienda;

public class Categoria {
    private int idCategoria;
    private String nombreCategoria;
    private String imagen; // sólo nombre archivo (p.ej. cat_xxx.jpg)

    public Categoria(int idCategoria, String nombreCategoria, String imagen) {
        this.idCategoria = idCategoria;
        this.nombreCategoria = nombreCategoria;
        this.imagen = imagen;
    }

    public int getIdCategoria() {
        return idCategoria;
    }

    public void setIdCategoria(int idCategoria) {
        this.idCategoria = idCategoria;
    }

    public String getNombreCategoria() {
        return nombreCategoria;
    }

    public void setNombreCategoria(String nombreCategoria) {
        this.nombreCategoria = nombreCategoria;
    }

    public String getImagen() {
        return imagen;
    }

    public void setImagen(String imagen) {
        this.imagen = imagen;
    }

    @Override
    public String toString() {
        return nombreCategoria;
    }
}
