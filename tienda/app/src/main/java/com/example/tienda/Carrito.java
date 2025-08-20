package com.example.tienda;

public class Carrito {
    private String id;
    private String nombre;
    private String descripcion;
    private String cantidad;
    private String nombreTalla;
    private String nombreCategoria;
    private String imagen; // Nombre del archivo de imagen
    private String precio;

    public Carrito(String id, String nombre, String descripcion, String cantidad,
                   String nombreTalla, String nombreCategoria, String imagen, String precio) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.nombreTalla = nombreTalla;
        this.nombreCategoria = nombreCategoria;
        this.imagen = imagen;
        this.precio = precio;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getCantidad() { return cantidad; }
    public String getNombreTalla() { return nombreTalla; }
    public String getNombreCategoria() { return nombreCategoria; }
    public String getImagen() { return imagen; } // <-- Getter para adaptador
    public String getPrecio() { return precio; }

    public void setCantidad(String cantidad) { this.cantidad = cantidad; }
}
