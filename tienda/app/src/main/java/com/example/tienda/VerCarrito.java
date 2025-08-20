package com.example.tienda;

import android.app.ProgressDialog;
import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class VerCarrito extends AppCompatActivity {

    private RecyclerView recyclerCarrito;
    private CarritoAdapter adapter;
    private ArrayList<Carrito> listaCarrito = new ArrayList<>();
    private ProgressDialog progressDialog;
    private int idUsuario;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver_carrito);

        recyclerCarrito = findViewById(R.id.recyclerCarrito);
        recyclerCarrito.setLayoutManager(new LinearLayoutManager(this));

        adapter = new CarritoAdapter(listaCarrito);
        recyclerCarrito.setAdapter(adapter);

        adapter.setOnItemClickListener(position -> {
            listaCarrito.remove(position);
            adapter.notifyItemRemoved(position);
            Toast.makeText(VerCarrito.this, "Producto eliminado del carrito", Toast.LENGTH_SHORT).show();
        });

        idUsuario = getIntent().getIntExtra("id_usuario", -1);

        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Cargando carrito...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        cargarCarrito();
    }

    private void cargarCarrito() {
        String url = Constantes.URL_LISTAR_CARRITO + "?id_usuario=" + idUsuario;

        StringRequest request = new StringRequest(Request.Method.GET, url,
                response -> {
                    progressDialog.dismiss();
                    try {
                        JSONArray jsonArray = new JSONArray(response);
                        listaCarrito.clear();

                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject obj = jsonArray.getJSONObject(i);

                            Carrito item = new Carrito(
                                    obj.getString("id"),
                                    obj.getString("nombre"),
                                    obj.getString("descripcion"),
                                    obj.getString("cantidad"),
                                    obj.getString("nombre_talla"),
                                    obj.getString("nombre_categoria"),
                                    obj.getString("imagen"),
                                    obj.getString("precio")
                            );
                            listaCarrito.add(item);
                        }
                        adapter.notifyDataSetChanged();
                    } catch (Exception e) {
                        Toast.makeText(this, "Error al parsear carrito: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(this, "Error al cargar carrito: " + error.getMessage(), Toast.LENGTH_LONG).show();
                });

        Volley.newRequestQueue(this).add(request);
    }
}
