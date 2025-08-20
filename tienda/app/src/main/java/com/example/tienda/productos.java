package com.example.tienda;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;

public class productos extends AppCompatActivity {

    private ArrayList<Item> listaTallas = new ArrayList<>();
    private ArrayList<Item> listaCategorias = new ArrayList<>();

    ImageButton btnVerProductos, btnAgregarCategoria, btnAgregarTalla, btnVerUsuarios,btnsalir;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_productos);
        btnsalir = findViewById(R.id.btn_salir);
        btnVerProductos = findViewById(R.id.btn_ver_productos);
        btnAgregarCategoria = findViewById(R.id.btn_agregar_categoria);
        btnAgregarTalla = findViewById(R.id.btn_agregar_talla);
        btnVerUsuarios = findViewById(R.id.btn_ver_usuarios);
        btnsalir.setOnClickListener(v -> startActivity(new Intent(productos.this, MainActivity.class)));
        btnVerProductos.setOnClickListener(v -> startActivity(new Intent(productos.this, Productosadmi.class)));
        btnAgregarCategoria.setOnClickListener(v -> startActivity(new Intent(productos.this, AgregarCategoria.class)));
        btnAgregarTalla.setOnClickListener(v -> startActivity(new Intent(productos.this, AgregarTalla.class)));
        btnVerUsuarios.setOnClickListener(v -> startActivity(new Intent(productos.this, VerUsuarios.class)));

        cargarTallas();
        cargarCategorias();
    }

    private void cargarTallas() {
        StringRequest request = new StringRequest(Request.Method.GET, Constantes.URL_LISTAR_TALLAS,
                response -> {
                    try {
                        JSONArray jsonArray = new JSONArray(response);
                        listaTallas.clear();
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject obj = jsonArray.getJSONObject(i);
                            listaTallas.add(new Item("", obj.getString("nombre_talla")));
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al cargar tallas", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error conexión tallas", Toast.LENGTH_SHORT).show());

        Volley.newRequestQueue(this).add(request);
    }

    private void cargarCategorias() {
        StringRequest request = new StringRequest(Request.Method.GET, Constantes.URL_LISTAR_CATEGORIAS,
                response -> {
                    try {
                        JSONArray jsonArray = new JSONArray(response);
                        listaCategorias.clear();
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject obj = jsonArray.getJSONObject(i);
                            listaCategorias.add(new Item("", obj.getString("nombre_categoria")));
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al cargar categorías", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error conexión categorías", Toast.LENGTH_SHORT).show());

        Volley.newRequestQueue(this).add(request);
    }

    public static class Item {
        private final String id;
        private final String nombre;

        public Item(String id, String nombre) {
            this.id = id;
            this.nombre = nombre;
        }

        public String getId() {
            return id;
        }

        public String getNombre() {
            return nombre;
        }

        @Override
        public String toString() {
            return nombre;
        }
    }
}
