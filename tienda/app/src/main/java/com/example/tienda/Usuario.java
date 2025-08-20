package com.example.tienda;

public class Usuario {
    private String id, nombre, apellidos, telefono, usuario;

    public Usuario(String id, String nombre, String apellidos, String telefono, String usuario) {
        this.id = id;
        this.nombre = nombre;
        this.apellidos = apellidos;
        this.telefono = telefono;
        this.usuario = usuario;
    }

    public String getId() { return id; }
    public String getNombre() { return nombre; }
    public String getApellidos() { return apellidos; }
    public String getTelefono() { return telefono; }
    public String getUsuario() { return usuario; }
}
