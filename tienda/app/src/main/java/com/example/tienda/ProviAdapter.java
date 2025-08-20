package com.example.tienda;

import android.content.Context;
import android.content.Intent;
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

import java.util.ArrayList;

public class ProviAdapter extends RecyclerView.Adapter<ProviAdapter.ViewHolder> {

    ArrayList<ProVisit> lista;
    Context context;

    public ProviAdapter(ArrayList<ProVisit> lista, Context context) {
        this.lista = lista;
        this.context = context;
    }

    @NonNull
    @Override
    public ProviAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_pro_visit, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ProviAdapter.ViewHolder holder, int position) {
        ProVisit p = lista.get(position);

        holder.tvNombre.setText(p.getNombre());
        holder.tvDescripcion.setText(p.getDescripcion());
        holder.tvPrecio.setText("$" + p.getPrecio());
        holder.tvCantidad.setText("Disponible: " + p.getCantidad());
        holder.tvTalla.setText("Talla: " + p.getNombreTalla());
        holder.tvCategoria.setText("Categoría: " + p.getNombreCategoria());

        if (p.getImagenBase64() != null && !p.getImagenBase64().isEmpty()) {
            byte[] decodedString = Base64.decode(p.getImagenBase64(), Base64.DEFAULT);
            holder.imagen.setImageBitmap(BitmapFactory.decodeByteArray(decodedString, 0, decodedString.length));
        }

        holder.btnComprar.setOnClickListener(v -> {
            Intent intent = new Intent(context, LoginUsuario.class); // tu activity de login
            context.startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvDescripcion, tvPrecio, tvCantidad, tvTalla, tvCategoria;
        ImageView imagen;
        Button btnComprar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvDescripcion = itemView.findViewById(R.id.tvDescripcion);
            tvPrecio = itemView.findViewById(R.id.tvPrecio);
            tvCantidad = itemView.findViewById(R.id.tvCantidad);
            tvTalla = itemView.findViewById(R.id.tvTalla);
            tvCategoria = itemView.findViewById(R.id.tvCategoria);
            imagen = itemView.findViewById(R.id.imgProducto);
            btnComprar = itemView.findViewById(R.id.btnComprar);
        }
    }
}
