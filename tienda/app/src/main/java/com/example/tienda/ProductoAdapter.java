package com.example.tienda;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class ProductoAdapter extends RecyclerView.Adapter<ProductoAdapter.ViewHolder> {

    private final List<Producto> listaProductos;
    private final OnProductoListener listener;
    private final Context context;

    public interface OnProductoListener {
        void onEditar(Producto producto);
        void onEliminar(Producto producto);
    }

    public ProductoAdapter(Context context, List<Producto> listaProductos, OnProductoListener listener) {
        this.context = context;
        this.listaProductos = listaProductos;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(context).inflate(R.layout.item_producto, parent, false);
        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Producto producto = listaProductos.get(position);

        holder.tvNombre.setText(producto.getNombre());
        holder.tvDescripcion.setText(producto.getDescripcion());
        holder.tvCantidad.setText("Cantidad: " + producto.getCantidad());
        holder.tvTalla.setText("Talla: " + producto.getNombreTalla());
        holder.tvCategoria.setText("Categoría: " + producto.getNombreCategoria());

        // Mostrar precio con formato $123.45 igual que en Productosadmi
        try {
            double precio = Double.parseDouble(producto.getPrecio());
            holder.tvPrecio.setText(String.format("Precio: $%.2f", precio));
        } catch (NumberFormatException e) {
            holder.tvPrecio.setText("Precio: No disponible");
        }

        // Mostrar imagen desde Base64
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

        // Botón Editar
        holder.btnEditar.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEditar(producto);
            }
        });

        // Botón Eliminar
        holder.btnEliminar.setOnClickListener(v -> {
            if (listener != null) {
                listener.onEliminar(producto);
            }
        });
    }

    @Override
    public int getItemCount() {
        return listaProductos.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProducto;
        TextView tvNombre, tvDescripcion, tvCantidad, tvTalla, tvCategoria, tvPrecio;
        Button btnEditar, btnEliminar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            imgProducto = itemView.findViewById(R.id.imgProducto);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvCantidad = itemView.findViewById(R.id.tvCantidad);
            tvTalla = itemView.findViewById(R.id.tvTalla);
            tvCategoria = itemView.findViewById(R.id.tvCategoria);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}
