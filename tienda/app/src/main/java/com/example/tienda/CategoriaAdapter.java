package com.example.tienda;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.Glide;

import java.util.List;

public class CategoriaAdapter extends RecyclerView.Adapter<CategoriaAdapter.ViewHolder> {

    private Context context;
    private List<Categoria> listaCategorias;
    private OnCategoriaListener listener;

    public interface OnCategoriaListener {
        void onEditar(Categoria categoria, int position);
        void onEliminar(Categoria categoria, int position);
    }

    public CategoriaAdapter(Context context, List<Categoria> listaCategorias, OnCategoriaListener listener) {
        this.context = context;
        this.listaCategorias = listaCategorias;
        this.listener = listener;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_categoria, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Categoria categoria = listaCategorias.get(position);
        holder.tvNombre.setText(categoria.getNombreCategoria());

        // Construye la URL completa para la imagen
        String imagenArchivo = categoria.getImagen();
        if (imagenArchivo != null && !imagenArchivo.isEmpty()) {
            String urlImagen = Constantes.ROOT_URL + "/iconos/" + imagenArchivo;
            Glide.with(context)
                    .load(urlImagen)
                    .placeholder(R.drawable.producto)
                    .error(R.drawable.producto)
                    .into(holder.imgCategoria);
        } else {
            holder.imgCategoria.setImageResource(R.drawable.producto);
        }

        holder.btnEditar.setOnClickListener(v -> {
            if (listener != null) listener.onEditar(categoria, position);
        });
        holder.btnEliminar.setOnClickListener(v -> {
            if (listener != null) listener.onEliminar(categoria, position);
        });
    }

    @Override
    public int getItemCount() {
        return listaCategorias.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre;
        ImageView imgCategoria;
        Button btnEditar, btnEliminar;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombreCategoria);
            imgCategoria = itemView.findViewById(R.id.imgCategoria);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}
