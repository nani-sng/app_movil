package com.example.tienda;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.util.Base64;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class Productosadmi extends AppCompatActivity {

    private RecyclerView recyclerProductos;
    private ProductoAdapter adapter;
    private ArrayList<Producto> listaProductos = new ArrayList<>();
    private EditText etNombre, etDescripcion, etCantidad, etPrecio;
    private Spinner spinnerTalla, spinnerCategoria;
    private Button btnGuardar, btnSeleccionarImagen;
    private ImageView imgView;
    private Bitmap bitmap;
    private String imagenOriginalBase64 = "";
    private ProgressDialog progressDialog;
    private static final int PICK_IMAGE_REQUEST = 1;
    private ArrayList<Item> listaTallas = new ArrayList<>();
    private ArrayList<Item> listaCategorias = new ArrayList<>();
    private boolean editando = false;
    private String idProductoEditar = null;
    private ImageButton btnMenu, btnAgregarTallas, btnAgregarCategoria, btnVerUsuarios;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_productosadmi);

        recyclerProductos = findViewById(R.id.recyclerProductos);
        recyclerProductos.setLayoutManager(new GridLayoutManager(this, 2));
        etNombre = findViewById(R.id.et_nombre);
        etDescripcion = findViewById(R.id.et_descripcion);
        etCantidad = findViewById(R.id.et_cantidad);
        etPrecio = findViewById(R.id.et_precio);
        spinnerTalla = findViewById(R.id.spinner_talla);
        spinnerCategoria = findViewById(R.id.spinner_categoria);
        btnGuardar = findViewById(R.id.btn_Guardar);
        btnSeleccionarImagen = findViewById(R.id.btn_Img);
        imgView = findViewById(R.id.imgUser);
        progressDialog = new ProgressDialog(this);

        adapter = new ProductoAdapter(this, listaProductos, new ProductoAdapter.OnProductoListener() {
            @Override
            public void onEditar(Producto producto) {
                cargarProductoParaEditar(producto);
            }

            @Override
            public void onEliminar(Producto producto) {
                confirmarEliminar(producto.getId());
            }
        });
        recyclerProductos.setAdapter(adapter);
        cargarTallas();
        cargarCategorias();
        cargarProductos();
        btnSeleccionarImagen.setOnClickListener(v -> abrirSelectorImagen());
        btnGuardar.setOnClickListener(v -> registrarOActualizarProducto());

        btnMenu = findViewById(R.id.btn_menu);
        btnAgregarTallas = findViewById(R.id.btn_agregar_tallas);
        btnAgregarCategoria = findViewById(R.id.btn_agregar_categoria);
        btnVerUsuarios = findViewById(R.id.btn_ver_usuarios);

        btnMenu.setOnClickListener(v -> {
            Intent intent = new Intent(Productosadmi.this, productos.class);
            startActivity(intent);
        });
        btnAgregarTallas.setOnClickListener(v -> {
            Intent intent = new Intent(Productosadmi.this, AgregarTalla.class);
            startActivity(intent);
        });
        btnAgregarCategoria.setOnClickListener(v -> {
            Intent intent = new Intent(Productosadmi.this, AgregarCategoria.class);
            startActivity(intent);
        });
        btnVerUsuarios.setOnClickListener(v -> {
            Intent intent = new Intent(Productosadmi.this, VerUsuarios.class);
            startActivity(intent);
        });
    }

    private void abrirSelectorImagen() {
        Intent intent = new Intent(Intent.ACTION_GET_CONTENT);
        intent.setType("image/*");
        startActivityForResult(Intent.createChooser(intent, "Selecciona imagen"), PICK_IMAGE_REQUEST);
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null && data.getData() != null) {
            Uri filePath = data.getData();
            try {
                bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), filePath);
                imgView.setImageBitmap(bitmap);
            } catch (IOException e) {
                e.printStackTrace();
                Toast.makeText(this, "Error al cargar imagen", Toast.LENGTH_SHORT).show();
            }
        }
    }

    private String convertirBitmapAString(Bitmap bmp) {
        ByteArrayOutputStream baos = new ByteArrayOutputStream();
        bmp.compress(Bitmap.CompressFormat.JPEG, 100, baos);
        byte[] bytes = baos.toByteArray();
        return Base64.encodeToString(bytes, Base64.DEFAULT);
    }

    private void registrarOActualizarProducto() {
        final String nombre = etNombre.getText().toString().trim();
        final String descripcion = etDescripcion.getText().toString().trim();
        final String cantidad = etCantidad.getText().toString().trim();
        final String precio = etPrecio.getText().toString().trim();
        final Item talla = (Item) spinnerTalla.getSelectedItem();
        final Item categoria = (Item) spinnerCategoria.getSelectedItem();

        if (nombre.isEmpty() || descripcion.isEmpty() || cantidad.isEmpty() || precio.isEmpty()
                || talla == null || categoria == null) {
            Toast.makeText(this, "Llena todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        String image;
        if (bitmap != null) {
            image = convertirBitmapAString(bitmap);
        } else if (editando) {
            image = imagenOriginalBase64;
        } else {
            Toast.makeText(this, "Selecciona una imagen", Toast.LENGTH_SHORT).show();
            return;
        }

        progressDialog.setMessage(editando ? "Actualizando producto..." : "Guardando producto...");
        progressDialog.show();

        String url = editando ? Constantes.URL_EDITAR_PRODUCTO : Constantes.URL_REGISTRO_PRODUCTO;

        StringRequest request = new StringRequest(Request.Method.POST, url,
                response -> {
                    progressDialog.dismiss();
                    if (response.toLowerCase().contains("exito") || response.toLowerCase().contains("insertado") || response.toLowerCase().contains("actualizado")) {
                        if (editando) {
                            Toast.makeText(this, "Producto editado", Toast.LENGTH_SHORT).show();
                            Producto productoEditado = new Producto(
                                    idProductoEditar,
                                    nombre,
                                    descripcion,
                                    cantidad,
                                    talla.getNombre(),
                                    categoria.getNombre(),
                                    image,
                                    precio
                            );
                            actualizarProductoEnLista(productoEditado);
                            bitmap = null;
                        } else {
                            Toast.makeText(this, "Producto guardado", Toast.LENGTH_SHORT).show();
                            cargarProductos();
                        }
                        limpiarCampos();
                    } else {
                        Toast.makeText(this, "Respuesta del servidor: " + response, Toast.LENGTH_LONG).show();
                    }
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(this, "Error conexión: " + error.getMessage(), Toast.LENGTH_LONG).show();
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                if (editando) params.put("id", idProductoEditar);
                params.put("nombre", nombre);
                params.put("descripcion", descripcion);
                params.put("nombre_talla", talla.getNombre());
                params.put("cantidad", cantidad);
                params.put("nombre_categoria", categoria.getNombre());
                params.put("precio", precio);
                params.put("imagen", image);
                return params;
            }
        };
        Volley.newRequestQueue(this).add(request);
    }

    private void actualizarProductoEnLista(Producto productoEditado) {
        for (int i = 0; i < listaProductos.size(); i++) {
            if (listaProductos.get(i).getId().equals(productoEditado.getId())) {
                listaProductos.set(i, productoEditado);
                adapter.notifyItemChanged(i);
                break;
            }
        }
    }

    private void cargarProductoParaEditar(Producto producto) {
        etNombre.setText(producto.getNombre());
        etDescripcion.setText(producto.getDescripcion());
        etCantidad.setText(producto.getCantidad());
        etPrecio.setText(producto.getPrecio());
        for (int i = 0; i < listaTallas.size(); i++) {
            if (listaTallas.get(i).getNombre().equals(producto.getNombreTalla())) {
                spinnerTalla.setSelection(i);
                break;
            }
        }
        for (int i = 0; i < listaCategorias.size(); i++) {
            if (listaCategorias.get(i).getNombre().equals(producto.getNombreCategoria())) {
                spinnerCategoria.setSelection(i);
                break;
            }
        }
        if (producto.getImagenBase64() != null && !producto.getImagenBase64().isEmpty()) {
            imagenOriginalBase64 = producto.getImagenBase64();
            byte[] bytes = Base64.decode(imagenOriginalBase64, Base64.DEFAULT);
            Bitmap bmp = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
            imgView.setImageBitmap(bmp);
            bitmap = null;
        } else {
            imgView.setImageResource(0);
            imagenOriginalBase64 = "";
            bitmap = null;
        }
        idProductoEditar = producto.getId();
        editando = true;
        btnGuardar.setText("Actualizar");
    }

    private void confirmarEliminar(String id) {
        new AlertDialog.Builder(this)
                .setTitle("Eliminar producto")
                .setMessage("¿Estás seguro de eliminar este producto?")
                .setPositiveButton("Sí", (dialog, which) -> eliminarProducto(id))
                .setNegativeButton("No", null)
                .show();
    }

    private void eliminarProducto(String id) {
        progressDialog.setMessage("Eliminando producto...");
        progressDialog.show();
        StringRequest request = new StringRequest(Request.Method.POST, Constantes.URL_ELIMINAR_PRODUCTO,
                response -> {
                    progressDialog.dismiss();
                    if (response.toLowerCase().contains("exito") || response.toLowerCase().contains("eliminado")) {
                        Toast.makeText(this, "Producto eliminado", Toast.LENGTH_SHORT).show();
                        cargarProductos();
                    } else {
                        Toast.makeText(this, "Error al eliminar: " + response, Toast.LENGTH_LONG).show();
                    }
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_LONG).show();
                }) {
            @Override
            protected Map<String, String> getParams() {
                Map<String,String> params = new HashMap<>();
                params.put("id", id);
                return params;
            }
        };
        Volley.newRequestQueue(this).add(request);
    }

    private void limpiarCampos() {
        etNombre.setText("");
        etDescripcion.setText("");
        etCantidad.setText("");
        etPrecio.setText("");
        spinnerTalla.setSelection(0);
        spinnerCategoria.setSelection(0);
        imgView.setImageResource(0);
        bitmap = null;
        imagenOriginalBase64 = "";
        editando = false;
        idProductoEditar = null;
        btnGuardar.setText("Guardar");
    }

    private void cargarProductos() {
        progressDialog.setMessage("Cargando productos...");
        progressDialog.show();
        StringRequest request = new StringRequest(Request.Method.GET, Constantes.URL_LISTAR_PRODUCTOS,
                response -> {
                    progressDialog.dismiss();
                    try {
                        JSONArray jsonArray = new JSONArray(response);
                        listaProductos.clear();
                        for (int i = 0; i < jsonArray.length(); i++) {
                            JSONObject obj = jsonArray.getJSONObject(i);
                            String id = obj.getString("id");
                            String nombre = obj.getString("nombre");
                            String descripcion = obj.getString("descripcion");
                            String cantidad = obj.getString("cantidad");
                            String nombreTalla = obj.getString("nombre_talla");
                            String nombreCategoria = obj.getString("nombre_categoria");
                            String imagen = obj.getString("imagen");
                            String precio = obj.getString("precio");
                            Producto producto = new Producto(id, nombre, descripcion, cantidad,
                                    nombreTalla, nombreCategoria, imagen, precio);
                            listaProductos.add(producto);
                        }
                        adapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al parsear datos", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(this, "Error al cargar productos: " + error.getMessage(), Toast.LENGTH_LONG).show();
                });
        Volley.newRequestQueue(this).add(request);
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
                        ArrayAdapter<Item> adapterTallas = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaTallas);
                        adapterTallas.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                        spinnerTalla.setAdapter(adapterTallas);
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
                        ArrayAdapter<Item> adapterCategorias = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, listaCategorias);
                        adapterCategorias.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
                        spinnerCategoria.setAdapter(adapterCategorias);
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
        public String getId() { return id; }
        public String getNombre() { return nombre; }
        @Override
        public String toString() { return nombre; }
    }
}
