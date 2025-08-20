package com.example.tienda;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;

import java.util.ArrayList;

public class CarritoAdapter extends RecyclerView.Adapter<CarritoAdapter.ViewHolder> {

    private ArrayList<Carrito> lista;
    private OnItemClickListener listener;

    // Interfaz para manejar clicks en eliminar
    public interface OnItemClickListener {
        void onEliminarClick(int position);
    }

    public void setOnItemClickListener(OnItemClickListener listener) {
        this.listener = listener;
    }

    public CarritoAdapter(ArrayList<Carrito> lista) {
        this.lista = lista;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.item_carrito, parent, false);
        return new ViewHolder(vista, listener);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Carrito item = lista.get(position);

        holder.tvNombre.setText(item.getNombre());
        holder.tvDescripcion.setText(item.getDescripcion());
        holder.tvCantidad.setText("Cantidad: " + item.getCantidad());
        holder.tvTalla.setText("Talla: " + item.getNombreTalla());
        holder.tvCategoria.setText("Categoría: " + item.getNombreCategoria());
        holder.tvPrecio.setText("Precio: $" + item.getPrecio());

        // Cargar la imagen desde la URL que viene en la BD
        String urlImagen = Constantes.ROOT_URL + item.getImagen(); // imagen = "imagenes/68a3ea48ebce9.jpg"
        Glide.with(holder.itemView.getContext())
                .load(urlImagen)
                .placeholder(R.drawable.vacio)
                .error(R.drawable.vacio)
                .into(holder.imgProducto);
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView imgProducto;
        TextView tvNombre, tvDescripcion, tvCantidad, tvTalla, tvCategoria, tvPrecio;
        Button btnEliminar;

        public ViewHolder(View itemView, OnItemClickListener listener) {
            super(itemView);
            imgProducto = itemView.findViewById(R.id.imgProductoCarrito);
            tvNombre = itemView.findViewById(R.id.tvNombreCarrito);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcionCarrito);
            tvCantidad = itemView.findViewById(R.id.tvCantidadCarrito);
            tvTalla = itemView.findViewById(R.id.tvTallaCarrito);
            tvCategoria = itemView.findViewById(R.id.tvCategoriaCarrito);
            tvPrecio = itemView.findViewById(R.id.tvPrecioCarrito);
            btnEliminar = itemView.findViewById(R.id.btnEliminarCarrito);

            btnEliminar.setOnClickListener(v -> {
                if (listener != null && getAdapterPosition() != RecyclerView.NO_POSITION) {
                    listener.onEliminarClick(getAdapterPosition());
                }
            });
        }
    }
}
