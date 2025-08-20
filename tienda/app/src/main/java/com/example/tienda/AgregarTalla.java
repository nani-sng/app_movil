package com.example.tienda;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AgregarTalla extends AppCompatActivity {

    private EditText etTalla;
    private Button btnAgregarTalla;
    private RecyclerView recyclerTallas;
    private ProgressDialog progressDialog;

    private ArrayList<Talla> tallasList;
    private TallaAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar_talla);

        // --- Inicializar vistas ---
        etTalla = findViewById(R.id.et_talla);
        btnAgregarTalla = findViewById(R.id.btn_guardar_talla);
        recyclerTallas = findViewById(R.id.recyclerTallas);
        progressDialog = new ProgressDialog(this);

        recyclerTallas.setLayoutManager(new LinearLayoutManager(this));
        tallasList = new ArrayList<>();
        adapter = new TallaAdapter(this, tallasList);
        recyclerTallas.setAdapter(adapter);

        btnAgregarTalla.setOnClickListener(v -> agregarTalla());

        // --- Barra inferior de navegación ---
        ImageButton btnMenu = findViewById(R.id.btn_menu);
        ImageButton btnVerProductos = findViewById(R.id.btn_ver_productos);
        ImageButton btnAgregarCategoria = findViewById(R.id.btn_agregar_categoria);
        ImageButton btnVerUsuarios = findViewById(R.id.btn_ver_usuarios);

        btnMenu.setOnClickListener(v -> {
            startActivity(new Intent(AgregarTalla.this, productos.class));
        });

        btnVerProductos.setOnClickListener(v -> {
            startActivity(new Intent(AgregarTalla.this, Productosadmi.class));
        });

        btnAgregarCategoria.setOnClickListener(v -> {
            startActivity(new Intent(AgregarTalla.this, AgregarCategoria.class));
        });

        btnVerUsuarios.setOnClickListener(v -> {
            startActivity(new Intent(AgregarTalla.this, VerUsuarios.class));
        });

        // Cargar tallas existentes
        cargarTallas();
    }

    private void agregarTalla() {
        String nombre = etTalla.getText().toString().trim();
        if (nombre.isEmpty()) {
            Toast.makeText(this, "Ingresa el nombre de la talla", Toast.LENGTH_SHORT).show();
            return;
        }

        progressDialog.setMessage("Agregando talla...");
        progressDialog.show();

        StringRequest request = new StringRequest(Request.Method.POST, Constantes.URL_REGISTRO_TALLA,
                response -> {
                    progressDialog.dismiss();
                    if (response.toLowerCase().contains("talla registrada")) {
                        Toast.makeText(this, "Talla agregada", Toast.LENGTH_SHORT).show();
                        etTalla.setText("");
                        cargarTallas();
                    } else {
                        Toast.makeText(this, response, Toast.LENGTH_LONG).show();
                    }
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(this, "Error de conexión", Toast.LENGTH_SHORT).show();
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("nombre_talla", nombre);
                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }

    private void cargarTallas() {
        tallasList.clear();
        JsonArrayRequest request = new JsonArrayRequest(Request.Method.GET, Constantes.URL_LISTAR_TALLAS, null,
                response -> {
                    try {
                        for (int i = 0; i < response.length(); i++) {
                            JSONObject obj = response.getJSONObject(i);
                            int id = obj.getInt("id_talla");
                            String nombre = obj.getString("nombre_talla");
                            tallasList.add(new Talla(id, nombre));
                        }
                        adapter.notifyDataSetChanged();
                    } catch (Exception e) {
                        Toast.makeText(this, "Error al procesar", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error al cargar tallas", Toast.LENGTH_SHORT).show()
        );

        Volley.newRequestQueue(this).add(request);
    }
}