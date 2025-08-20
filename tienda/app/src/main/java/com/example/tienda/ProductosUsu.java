package com.example.tienda;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.util.Base64;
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

public class ProductosUsu extends AppCompatActivity {

    private RecyclerView recyclerProductos;
    private ProAdapterUsu adapter;
    private ArrayList<Producto> listaProductos = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ver_productos);

        recyclerProductos = findViewById(R.id.recyclerProductos);
        recyclerProductos.setLayoutManager(new GridLayoutManager(this, 2));

        adapter = new ProAdapterUsu(listaProductos);
        recyclerProductos.setAdapter(adapter);

        cargarProductos();
    }

    private void cargarProductos() {
        StringRequest request = new StringRequest(Request.Method.GET, Constantes.URL_LISTAR_PRODUCTOS,
                response -> {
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

                            Producto producto = new Producto(id, nombre, descripcion, cantidad,
                                    nombreTalla, nombreCategoria, precio, imagen);
                            listaProductos.add(producto);
                        }
                        adapter.notifyDataSetChanged();
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error al parsear productos", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> Toast.makeText(this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_LONG).show());

        Volley.newRequestQueue(this).add(request);
    }

    // Adaptador interno para mostrar productos
    public static class ProAdapterUsu extends RecyclerView.Adapter<ProAdapterUsu.ViewHolder> {

        private final ArrayList<Producto> listaProductos;

        public ProAdapterUsu(ArrayList<Producto> listaProductos) {
            this.listaProductos = listaProductos;
        }

        @Override
        public ViewHolder onCreateViewHolder(android.view.ViewGroup parent, int viewType) {
            android.view.View vista = android.view.LayoutInflater.from(parent.getContext())
                    .inflate(R.layout.item_productos_usu, parent, false);
            return new ViewHolder(vista);
        }

        @Override
        public void onBindViewHolder(ViewHolder holder, int position) {
            Producto producto = listaProductos.get(position);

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
        }

        @Override
        public int getItemCount() {
            return listaProductos.size();
        }

        public static class ViewHolder extends RecyclerView.ViewHolder {
            android.widget.ImageView imgProducto;
            android.widget.TextView tvNombre, tvDescripcion, tvCantidad, tvTalla, tvCategoria, tvPrecio;

            public ViewHolder(android.view.View itemView) {
                super(itemView);
                imgProducto = itemView.findViewById(R.id.imgProducto);
                tvNombre = itemView.findViewById(R.id.tvNombre);
                tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
                tvCantidad = itemView.findViewById(R.id.tvCantidad);
                tvTalla = itemView.findViewById(R.id.tvTalla);
                tvCategoria = itemView.findViewById(R.id.tvCategoria);
                tvPrecio = itemView.findViewById(R.id.tvPrecio);
            }
        }
    }
}
