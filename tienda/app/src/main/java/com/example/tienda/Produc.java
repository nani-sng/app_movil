package com.example.tienda;

public class Produc {
    private String id;
    private String nombre;
    private String descripcion;
    private String cantidad;
    private String nombreTalla;
    private String nombreCategoria;
    private String imagenBase64;
    private String precio;

    public Produc(String id, String nombre, String descripcion, String cantidad,
                  String nombreTalla, String nombreCategoria, String imagenBase64, String precio) {
        this.id = id;
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.cantidad = cantidad;
        this.nombreTalla = nombreTalla;
        this.nombreCategoria = nombreCategoria;
        this.imagenBase64 = imagenBase64;
        this.precio = precio;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getDescripcion() { return descripcion; }
    public String getCantidad() { return cantidad; }
    public void setCantidad(String cantidad) { this.cantidad = cantidad; }
    public String getNombreTalla() { return nombreTalla; }
    public String getNombreCategoria() { return nombreCategoria; }
    public String getImagenBase64() { return imagenBase64; }
    public String getPrecio() { return precio; }

    public int getCantidadInt() {
        try {
            return Integer.parseInt(cantidad);
        } catch (NumberFormatException e) {
            return 0;
        }
    }
}
