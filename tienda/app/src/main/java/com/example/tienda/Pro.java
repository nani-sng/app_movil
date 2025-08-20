package com.example.tienda;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.ArrayList;

public class Pro extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<ProVisit> listaProductos;
    ProviAdapter adapter;

    ImageButton btnInicio, btnAspectos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_pro);

        // RecyclerView
        recyclerView = findViewById(R.id.recyclerProductos);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 2);
        recyclerView.setLayoutManager(gridLayoutManager);

        listaProductos = new ArrayList<>();
        adapter = new ProviAdapter(listaProductos, this);
        recyclerView.setAdapter(adapter);

        cargarProductos();

        // Barra inferior
        btnInicio = findViewById(R.id.btn_inicio);
        btnAspectos = findViewById(R.id.btn_aspectos);

        btnInicio.setOnClickListener(v -> {
            // Abrir la actividad de inicio
            Intent intent = new Intent(Pro.this, MainActivity.class); // Cambia MainActivity por tu actividad de inicio
            startActivity(intent);
        });

        btnAspectos.setOnClickListener(v -> {
            // Abrir la actividad de aspectos
            Intent intent = new Intent(Pro.this, AspectosActivity.class);
            startActivity(intent);
        });
    }

    private void cargarProductos() {
        RequestQueue queue = Volley.newRequestQueue(this);

        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, Constantes.URL_LISTAR_PRODUCTOS, null,
                response -> {
                    listaProductos.clear();
                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject obj = response.getJSONObject(i);

                            listaProductos.add(new ProVisit(
                                    String.valueOf(obj.getInt("id")),
                                    obj.getString("nombre"),
                                    obj.getString("descripcion"),
                                    String.valueOf(obj.getInt("cantidad")),
                                    obj.getString("nombre_talla"),
                                    obj.getString("nombre_categoria"),
                                    obj.getString("imagen"),
                                    String.valueOf(obj.getDouble("precio"))
                            ));
                        }
                    } catch (Exception e) {
                        e.printStackTrace();
                        Toast.makeText(Pro.this, "Error al procesar productos", Toast.LENGTH_SHORT).show();
                    }
                    adapter.notifyDataSetChanged();
                },
                error -> Toast.makeText(Pro.this, "Error al cargar productos", Toast.LENGTH_SHORT).show()
        );

        queue.add(request);
    }
}
