package com.example.tienda;

import android.app.AlertDialog;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.InputType;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public class ProAdapterUsu extends RecyclerView.Adapter<ProAdapterUsu.ViewHolder> {

    private ArrayList<Produc> productos;
    private Context context;
    private int idUsuario;

    public ProAdapterUsu(Context context, ArrayList<Produc> productos, int idUsuario) {
        this.context = context;
        this.productos = productos;
        this.idUsuario = idUsuario;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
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

        // Imagen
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

        // Agregar al carrito
        holder.btnAgregarCarrito.setOnClickListener(v -> {
            int disponible;
            try {
                disponible = Integer.parseInt(producto.getCantidad());
            } catch (NumberFormatException e) {
                disponible = 0;
            }

            if (disponible > 0) {
                AlertDialog.Builder builder = new AlertDialog.Builder(context);
                builder.setTitle("Cantidad a agregar");

                final EditText input = new EditText(context);
                input.setInputType(InputType.TYPE_CLASS_NUMBER);
                input.setHint("Máx: " + disponible);
                builder.setView(input);

                int finalDisponible = disponible;
                builder.setPositiveButton("Agregar", (dialog, which) -> {
                    String cantidadStr = input.getText().toString().trim();
                    if (!cantidadStr.isEmpty()) {
                        int cantidad;
                        try {
                            cantidad = Integer.parseInt(cantidadStr);
                        } catch (NumberFormatException ex) {
                            Toast.makeText(context, "Cantidad inválida", Toast.LENGTH_SHORT).show();
                            return;
                        }

                        if (cantidad > 0 && cantidad <= finalDisponible) {
                            agregarAlCarrito(producto, cantidad);
                            producto.setCantidad(String.valueOf(finalDisponible - cantidad));
                            notifyItemChanged(position);
                        } else {
                            Toast.makeText(context, "Cantidad inválida", Toast.LENGTH_SHORT).show();
                        }
                    } else {
                        Toast.makeText(context, "Ingrese una cantidad", Toast.LENGTH_SHORT).show();
                    }
                });

                builder.setNegativeButton("Cancelar", (dialog, which) -> dialog.cancel());
                builder.show();
            } else {
                Toast.makeText(context, "Producto sin stock", Toast.LENGTH_SHORT).show();
            }
        });
    }

    @Override
    public int getItemCount() {
        return productos.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProducto;
        TextView tvNombre, tvDescripcion, tvCantidad, tvTalla, tvCategoria, tvPrecio;
        Button btnAgregarCarrito;

        public ViewHolder(View itemView) {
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

    private void agregarAlCarrito(Produc producto, int cantidad) {
        StringRequest request = new StringRequest(Request.Method.POST, Constantes.URL_AGREGAR_CARRITO,
                response -> Toast.makeText(context, "Producto agregado al carrito", Toast.LENGTH_SHORT).show(),
                error -> Toast.makeText(context, "Error al agregar al carrito: " + error.getMessage(), Toast.LENGTH_LONG).show()) {
            @Override
            protected Map<String, String> getParams() {
                Map<String,String> params = new HashMap<>();
                params.put("id_usuario", String.valueOf(idUsuario));
                params.put("id_producto", producto.getId());
                params.put("cantidad", String.valueOf(cantidad));
                return params;
            }
        };

        Volley.newRequestQueue(context).add(request);
    }
}
