package com.example.tienda;

import android.app.AlertDialog;
import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.view.View;
import android.widget.*;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;
import com.bumptech.glide.Glide;
import org.json.JSONObject;
import java.io.ByteArrayOutputStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class AgregarCategoria extends AppCompatActivity implements CategoriaAdapter.OnCategoriaListener {

    private static final int PICK_IMAGE = 1;
    private EditText etCategoria;
    private Button btnAgregarCategoria, btnSelectImage;
    private ImageView imgPreview;
    private RecyclerView recyclerCategorias;
    private ProgressDialog progressDialog;

    private String base64Image = "";
    private ArrayList<Categoria> categoriasList;
    private CategoriaAdapter adapter;

    private boolean editando = false;
    private int editCategoriaId = -1;
    private int editCategoriaPosition = -1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_agregar_categoria);

        etCategoria = findViewById(R.id.et_categoria);
        btnAgregarCategoria = findViewById(R.id.btn_guardar_categoria);
        btnSelectImage = findViewById(R.id.btn_select_image);
        imgPreview = findViewById(R.id.img_preview);
        recyclerCategorias = findViewById(R.id.recyclerCategorias);

        ImageButton btnMenu = findViewById(R.id.btn_menu);
        ImageButton btnVerProductos = findViewById(R.id.btn_ver_productos);
        ImageButton btnAgregarTalla = findViewById(R.id.btn_agregar_talla);
        ImageButton btnVerUsuarios = findViewById(R.id.btn_ver_usuarios);

        btnMenu.setOnClickListener(v -> {
            Intent intent = new Intent(AgregarCategoria.this, productos.class);
            startActivity(intent);
        });

        btnVerProductos.setOnClickListener(v -> {
            Intent intent = new Intent(AgregarCategoria.this, Productosadmi.class);
            startActivity(intent);
        });

        btnAgregarTalla.setOnClickListener(v -> {
            Intent intent = new Intent(AgregarCategoria.this, AgregarTalla.class);
            startActivity(intent);
        });

        btnVerUsuarios.setOnClickListener(v -> {
            Intent intent = new Intent(AgregarCategoria.this, VerUsuarios.class);
            startActivity(intent);
        });

        progressDialog = new ProgressDialog(this);
        progressDialog.setCancelable(false);

        categoriasList = new ArrayList<>();
        adapter = new CategoriaAdapter(this, categoriasList, this);
        recyclerCategorias.setLayoutManager(new LinearLayoutManager(this));
        recyclerCategorias.setAdapter(adapter);

        btnSelectImage.setOnClickListener(v -> seleccionarImagen());
        btnAgregarCategoria.setOnClickListener(v -> {
            if (editando) {
                editarCategoria();
            } else {
                agregarCategoria();
            }
        });

        cargarCategorias();
    }
    private void seleccionarImagen() {
        Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        startActivityForResult(intent, PICK_IMAGE);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == PICK_IMAGE && resultCode == RESULT_OK && data != null) {
            Uri imageUri = data.getData();
            try {
                Bitmap bitmap = MediaStore.Images.Media.getBitmap(this.getContentResolver(), imageUri);
                imgPreview.setImageBitmap(bitmap);
                imgPreview.setVisibility(View.VISIBLE);
                base64Image = convertirABase64(bitmap);
            } catch (Exception e) {
                Toast.makeText(this, "Error al cargar imagen", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private String convertirABase64(Bitmap bitmap) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bitmap.compress(Bitmap.CompressFormat.JPEG, 70, baos);
        byte[] imageBytes = baos.toByteArray();
        return Base64.encodeToString(imageBytes, Base64.NO_WRAP);
    }
    private void agregarCategoria() {
        String nombre = etCategoria.getText().toString().trim();

        if (nombre.isEmpty()) {
            Toast.makeText(this, "Ingresa el nombre de la categoría", Toast.LENGTH_SHORT).show();
            return;
        }

        if (base64Image.isEmpty()) {
            Toast.makeText(this, "Selecciona una imagen para la categoría", Toast.LENGTH_SHORT).show();
            return;
        }

        progressDialog.setMessage("Agregando categoría...");
        progressDialog.show();

        StringRequest request = new StringRequest(Request.Method.POST, Constantes.URL_REGISTRO_CATEGORIA,
                response -> {
                    progressDialog.dismiss();
                    if (response.toLowerCase().contains("categoría registrada")) {
                        Toast.makeText(this, "Categoría agregada correctamente", Toast.LENGTH_SHORT).show();
                        limpiarFormulario();
                        cargarCategorias();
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
                params.put("nombre_categoria", nombre);
                params.put("imagen", base64Image);
                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }

    private void editarCategoria() {
        String nombre = etCategoria.getText().toString().trim();

        if (nombre.isEmpty()) {
            Toast.makeText(this, "Ingresa el nombre de la categoría", Toast.LENGTH_SHORT).show();
            return;
        }

        progressDialog.setMessage("Actualizando categoría...");
        progressDialog.show();

        StringRequest request = new StringRequest(Request.Method.POST, Constantes.URL_EDITAR_CATEGORIA,
                response -> {
                    progressDialog.dismiss();
                    try {
                        JSONObject json = new JSONObject(response);
                        if (json.has("success")) {
                            Toast.makeText(this, "Categoría actualizada", Toast.LENGTH_SHORT).show();
                            Categoria cat = categoriasList.get(editCategoriaPosition);
                            cat.setNombreCategoria(nombre);
                            adapter.notifyItemChanged(editCategoriaPosition);
                            limpiarFormulario();
                            cargarCategorias();
                        } else if (json.has("error")) {
                            Toast.makeText(this, json.getString("error"), Toast.LENGTH_LONG).show();
                        }
                    } catch (Exception e) {
                        Toast.makeText(this, "Respuesta inválida del servidor", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(this, "Error de conexión", Toast.LENGTH_SHORT).show();
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id_categoria", String.valueOf(editCategoriaId));
                params.put("nombre_categoria", nombre);
                if (!base64Image.isEmpty()) {
                    params.put("imagen", base64Image);
                }
                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }

    private void limpiarFormulario() {
        etCategoria.setText("");
        imgPreview.setImageBitmap(null);
        imgPreview.setVisibility(View.GONE);
        base64Image = "";
        editando = false;
        editCategoriaId = -1;
        editCategoriaPosition = -1;
        btnAgregarCategoria.setText("Agregar categoría");
    }

    private void cargarCategorias() {
        categoriasList.clear();

        progressDialog.setMessage("Cargando categorías...");
        progressDialog.show();

        JsonArrayRequest request = new JsonArrayRequest(Constantes.URL_LISTAR_CATEGORIAS,
                response -> {
                    progressDialog.dismiss();
                    for (int i = 0; i < response.length(); i++) {
                        try {
                            JSONObject obj = response.getJSONObject(i);
                            int id = obj.getInt("id_categoria");
                            String nombre = obj.getString("nombre_categoria");
                            String imagen = obj.getString("imagen");
                            categoriasList.add(new Categoria(id, nombre, imagen));
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                    adapter.notifyDataSetChanged();
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(this, "Error al cargar categorías", Toast.LENGTH_SHORT).show();
                });

        Volley.newRequestQueue(this).add(request);
    }

    @Override
    public void onEditar(Categoria categoria, int position) {
        editando = true;
        editCategoriaId = categoria.getIdCategoria();
        editCategoriaPosition = position;
        etCategoria.setText(categoria.getNombreCategoria());

        if (categoria.getImagen() != null && !categoria.getImagen().isEmpty()) {
            String urlImagen = Constantes.ROOT_URL + "/iconos/" + categoria.getImagen();
            Glide.with(this)
                    .load(urlImagen)
                    .placeholder(R.drawable.vacio)
                    .error(R.drawable.vacio)
                    .into(imgPreview);
            imgPreview.setVisibility(View.VISIBLE);
            base64Image = "";
        } else {
            imgPreview.setVisibility(View.GONE);
            base64Image = "";
        }

        btnAgregarCategoria.setText("Actualizar categoría");
    }

    @Override
    public void onEliminar(Categoria categoria, int position) {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar categoría")
                .setMessage("¿Seguro que quieres eliminar la categoría '" + categoria.getNombreCategoria() + "'?")
                .setPositiveButton("Sí", (dialog, which) -> eliminarCategoria(categoria.getIdCategoria(), position))
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void eliminarCategoria(int idCategoria, int position) {
        progressDialog.setMessage("Eliminando categoría...");
        progressDialog.show();

        StringRequest request = new StringRequest(Request.Method.POST, Constantes.URL_ELIMINAR_CATEGORIA,
                response -> {
                    progressDialog.dismiss();
                    try {
                        JSONObject json = new JSONObject(response);
                        if (json.has("success")) {
                            Toast.makeText(this, "Categoría eliminada", Toast.LENGTH_SHORT).show();
                            categoriasList.remove(position);
                            adapter.notifyItemRemoved(position);
                            limpiarFormulario();
                        } else if (json.has("error")) {
                            Toast.makeText(this, json.getString("error"), Toast.LENGTH_LONG).show();
                        }
                    } catch (Exception e) {
                        Toast.makeText(this, "Respuesta inválida del servidor", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(this, "Error de conexión", Toast.LENGTH_SHORT).show();
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String,String> params = new HashMap<>();
                params.put("id_categoria", String.valueOf(idCategoria));
                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }
}
