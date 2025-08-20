package com.example.tienda;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class UsuarioAdapter extends RecyclerView.Adapter<UsuarioAdapter.ViewHolder> {

    private List<Usuario> lista;
    private Context context;

    public UsuarioAdapter(List<Usuario> lista, Context context) {
        this.lista = lista;
        this.context = context;
    }

    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View vista = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_usuario, parent, false);
        return new ViewHolder(vista);
    }

    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {
        Usuario user = lista.get(position);
        holder.tvNombre.setText("Nombre: " + user.getNombre());
        holder.tvApellidos.setText("Apellidos: " + user.getApellidos());
        holder.tvTelefono.setText("Tel: " + user.getTelefono());
        holder.tvUsuario.setText("Usuario: " + user.getUsuario());

        holder.btnEliminar.setOnClickListener(v -> {
            if (context instanceof VerUsuarios) {
                ((VerUsuarios) context).confirmarEliminar(user.getId());
            }
        });
    }

    @Override
    public int getItemCount() {
        return lista.size();
    }

    public static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombre, tvApellidos, tvTelefono, tvUsuario;
        Button btnEliminar;

        public ViewHolder(View itemView) {
            super(itemView);
            tvNombre = itemView.findViewById(R.id.tvNombre);
            tvApellidos = itemView.findViewById(R.id.tvApellidos);
            tvTelefono = itemView.findViewById(R.id.tvTelefono);
            tvUsuario = itemView.findViewById(R.id.tvUsuario);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }
}
