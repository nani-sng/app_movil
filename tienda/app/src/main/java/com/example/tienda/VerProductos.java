package com.example.tienda;

import android.app.ProgressDialog;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
import android.widget.ImageButton;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class VerProductos extends AppCompatActivity {

    private RecyclerView recyclerProductos;
    private ProAdapterUsu adapter;
    private ArrayList<Produc> listaProductos = new ArrayList<>();
    private ProgressDialog progressDialog;

    private int idUsuario;
    private String nombreUsuario;

    private TextView tvNombreUsuario;
    private ImageButton btnCarrito, btnSalir;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver_productos);

        // Referencias
        tvNombreUsuario = findViewById(R.id.tvNombreUsuario);
        btnCarrito = findViewById(R.id.btn_carrito);
        btnSalir = findViewById(R.id.btn_salir);
        recyclerProductos = findViewById(R.id.recyclerProductos);

        // Datos recibidos del login
        idUsuario = getIntent().getIntExtra("id_usuario", -1);
        nombreUsuario = getIntent().getStringExtra("nombre_usuario");

        if (nombreUsuario != null) {
            tvNombreUsuario.setText("Bienvenido, " + nombreUsuario);
        } else {
            tvNombreUsuario.setText("Bienvenido");
        }

        // Botón Ver Carrito
        btnCarrito.setOnClickListener(v -> {
            Intent intent = new Intent(VerProductos.this, VerCarrito.class);
            intent.putExtra("id_usuario", idUsuario);
            startActivity(intent);
        });

        // Botón Cerrar Sesión
        btnSalir.setOnClickListener(v -> {
            getSharedPreferences("datos_usuario", MODE_PRIVATE).edit().clear().apply();
            Intent intent = new Intent(VerProductos.this, LoginUsuario.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });

        // Configuración del RecyclerView
        recyclerProductos.setLayoutManager(new GridLayoutManager(this, 2));
        adapter = new ProAdapterUsu(listaProductos);
        recyclerProductos.setAdapter(adapter);

        // Cargar productos
        progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Cargando productos...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        cargarProductos();
    }

    private void cargarProductos() {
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
                            String precio = obj.getString("precio");
                            String imagen = obj.getString("imagen");

                            Produc producto = new Produc(id, nombre, descripcion, cantidad,
                                    nombreTalla, nombreCategoria, imagen, precio);
                            listaProductos.add(producto);
                        }
                        adapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        Toast.makeText(this, "Error al parsear productos", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(this, "Error al cargar productos: " + error.getMessage(), Toast.LENGTH_LONG).show();
                });

        Volley.newRequestQueue(this).add(request);
    }

    // Adaptador de productos
    public class ProAdapterUsu extends RecyclerView.Adapter<ProAdapterUsu.ViewHolder> {

        private ArrayList<Produc> productos;

        public ProAdapterUsu(ArrayList<Produc> productos) {
            this.productos = productos;
        }

        @Override
        public ViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
            android.view.View vista = android.view.LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_productos_usu, parent, false);
            return new ViewHolder(vista);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            Produc producto = productos.get(position);

            holder.tvNombre.setText(producto.getNombre());
            holder.tvDescripcion.setText(producto.getDescripcion());
            holder.tvCantidad.setText("Cantidad: " + producto.getCantidad());
            holder.tvTalla.setText("Talla: " + producto.getNombreTalla());
            holder.tvCategoria.setText("Categoría: " + producto.getNombreCategoria());
            holder.tvPrecio.setText("Precio: $" + producto.getPrecio());

            if (producto.getImagenBase64() != null && !producto.getImagenBase64().isEmpty()) {
                try {
                    byte[] bytes = Base64.decode(producto.getImagenBase64(), Base64.DEFAULT);
                    Bitmap bitmap = BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
                    holder.imgProducto.setImageBitmap(bitmap);
                } catch (Exception e) {
                    holder.imgProducto.setImageResource(R.drawable.vacio);
                }
            } else {
                holder.imgProducto.setImageResource(R.drawable.vacio);
            }

            holder.btnAgregarCarrito.setOnClickListener(v -> {
                int cantidadActual = Integer.parseInt(producto.getCantidad());
                if (cantidadActual > 0) {
                    agregarAlCarrito(producto, position);
                } else {
                    Toast.makeText(VerProductos.this, "Producto sin stock", Toast.LENGTH_SHORT).show();
                }
            });
        }

        @Override
        public int getItemCount() {
            return productos.size();
        }

        public class ViewHolder extends RecyclerView.ViewHolder {
            android.widget.ImageView imgProducto;
            android.widget.TextView tvNombre, tvDescripcion, tvCantidad, tvTalla, tvCategoria, tvPrecio;
            android.widget.Button btnAgregarCarrito;

            public ViewHolder(android.view.View itemView) {
                super(itemView);
                imgProducto = itemView.findViewById(R.id.imgProducto);
                tvNombre = itemView.findViewById(R.id.tvNombre);
                tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
                tvCantidad = itemView.findViewById(R.id.tvCantidad);
                tvTalla = itemView.findViewById(R.id.tvTalla);
                tvCategoria = itemView.findViewById(R.id.tvCategoria);
                tvPrecio = itemView.findViewById(R.id.tvPrecio);
                btnAgregarCarrito = itemView.findViewById(R.id.btnAgregarCarrito);
            }
        }
    }

    // Método actualizado para agregar al carrito y disminuir cantidad local
    private void agregarAlCarrito(Produc producto, int position) {
        StringRequest request = new StringRequest(Request.Method.POST, Constantes.URL_AGREGAR_CARRITO,
                response -> {
                    Toast.makeText(VerProductos.this, "Producto agregado al carrito", Toast.LENGTH_SHORT).show();

                    // Reducir cantidad localmente
                    int nuevaCantidad = Integer.parseInt(producto.getCantidad()) - 1;
                    producto.setCantidad(String.valueOf(nuevaCantidad));

                    // Notificar al adaptador que cambió este item
                    adapter.notifyItemChanged(position);
                },
                error -> Toast.makeText(VerProductos.this, "Error al agregar al carrito: " + error.getMessage(), Toast.LENGTH_LONG).show()) {
            @Override
            protected Map<String, String> getParams() {
                Map<String,String> params = new HashMap<>();
                params.put("id_usuario", String.valueOf(idUsuario));
                params.put("id_producto", producto.getId());
                params.put("cantidad", "1");
                return params;
            }
        };

        Volley.newRequestQueue(this).add(request);
    }
}
