package com.example.tienda;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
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

public class VerUsuarios extends AppCompatActivity {

    RecyclerView recyclerView;
    ArrayList<Usuario> listaUsuarios;
    UsuarioAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver_usuarios);

        recyclerView = findViewById(R.id.recyclerUsuarios);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        listaUsuarios = new ArrayList<>();
        adapter = new UsuarioAdapter(listaUsuarios, this);
        recyclerView.setAdapter(adapter);

        obtenerUsuarios();
    }

    private void obtenerUsuarios() {
        StringRequest request = new StringRequest(Request.Method.GET, Constantes.URL_LISTAR_USUARIOS,
                response -> {
                    try {
                        JSONArray array = new JSONArray(response);
                        listaUsuarios.clear();
                        for (int i = 0; i < array.length(); i++) {
                            JSONObject usuario = array.getJSONObject(i);
                            listaUsuarios.add(new Usuario(
                                    usuario.getString("id"),
                                    usuario.getString("nombre"),
                                    usuario.getString("apellidos"),
                                    usuario.getString("telefono"),
                                    usuario.getString("usuario")
                            ));
                        }
                        adapter.notifyDataSetChanged();
                    } catch (Exception e) {
                        Toast.makeText(this, "Error: " + e.getMessage(), Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión", Toast.LENGTH_SHORT).show()
        );
        Volley.newRequestQueue(this).add(request);
    }

    public void confirmarEliminar(String idUsuario) {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar usuario")
                .setMessage("¿Deseas eliminar este usuario?")
                .setPositiveButton("Sí", (dialog, which) -> eliminarUsuario(idUsuario))
                .setNegativeButton("No", null)
                .show();
    }

    private void eliminarUsuario(String idUsuario) {
        StringRequest request = new StringRequest(Request.Method.POST, Constantes.URL_ELIMINAR_USUARIO,
                response -> {
                    Toast.makeText(this, response, Toast.LENGTH_SHORT).show();
                    obtenerUsuarios(); // actualizar lista
                },
                error -> Toast.makeText(this, "Error al eliminar", Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected java.util.Map<String, String> getParams() {
                java.util.Map<String, String> params = new java.util.HashMap<>();
                params.put("id", idUsuario);
                return params;
            }
        };
        Volley.newRequestQueue(this).add(request);
    }
}
