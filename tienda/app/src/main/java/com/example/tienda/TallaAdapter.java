package com.example.tienda;

import android.app.AlertDialog;
import android.content.Context;
import android.text.InputType;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.*;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TallaAdapter extends RecyclerView.Adapter<TallaAdapter.TallaViewHolder> {

    private Context context;
    private List<Talla> listaTallas;

    public TallaAdapter(Context context, List<Talla> listaTallas) {
        this.context = context;
        this.listaTallas = listaTallas;
    }

    @NonNull
    @Override
    public TallaViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.item_talla, parent, false);
        return new TallaViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull TallaViewHolder holder, int position) {
        Talla talla = listaTallas.get(position);
        holder.tvNombreTalla.setText(talla.getNombreTalla());

        holder.btnEditar.setOnClickListener(v -> mostrarDialogoEditar(talla, position));
        holder.btnEliminar.setOnClickListener(v -> eliminarTalla(talla.getIdTalla(), position));
    }

    @Override
    public int getItemCount() {
        return listaTallas.size();
    }

    public class TallaViewHolder extends RecyclerView.ViewHolder {
        TextView tvNombreTalla;
        Button btnEditar, btnEliminar;

        public TallaViewHolder(@NonNull View itemView) {
            super(itemView);
            tvNombreTalla = itemView.findViewById(R.id.tvNombreTalla);
            btnEditar = itemView.findViewById(R.id.btnEditar);
            btnEliminar = itemView.findViewById(R.id.btnEliminar);
        }
    }

    private void mostrarDialogoEditar(Talla talla, int position) {
        EditText input = new EditText(context);
        input.setInputType(InputType.TYPE_CLASS_TEXT);
        input.setText(talla.getNombreTalla());

        new AlertDialog.Builder(context)
                .setTitle("Editar Talla")
                .setView(input)
                .setPositiveButton("Guardar", (dialog, which) -> {
                    String nuevoNombre = input.getText().toString().trim();
                    if (!nuevoNombre.isEmpty()) {
                        actualizarTalla(talla.getIdTalla(), nuevoNombre, position);
                    } else {
                        Toast.makeText(context, "El nombre no puede estar vacío", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }

    private void actualizarTalla(int idTalla, String nuevoNombre, int position) {
        StringRequest request = new StringRequest(Request.Method.POST, Constantes.URL_EDITAR_TALLA,
                response -> {
                    Toast.makeText(context, "Talla actualizada correctamente", Toast.LENGTH_SHORT).show();
                    listaTallas.get(position).setNombreTalla(nuevoNombre);
                    notifyItemChanged(position);
                },
                error -> Toast.makeText(context, "Error al actualizar talla", Toast.LENGTH_SHORT).show()
        ) {
            @Override
            protected Map<String, String> getParams() {
                Map<String, String> params = new HashMap<>();
                params.put("id_talla", String.valueOf(idTalla));
                params.put("nombre_talla", nuevoNombre);
                return params;
            }
        };

        Volley.newRequestQueue(context).add(request);
    }

    private void eliminarTalla(int idTalla, int position) {
        new AlertDialog.Builder(context)
                .setTitle("Confirmar eliminación")
                .setMessage("¿Estás seguro de eliminar esta talla?")
                .setPositiveButton("Sí", (dialog, which) -> {
                    StringRequest request = new StringRequest(Request.Method.POST, Constantes.URL_ELIMINAR_TALLA,
                            response -> {
                                Toast.makeText(context, "Talla eliminada", Toast.LENGTH_SHORT).show();
                                listaTallas.remove(position);
                                notifyItemRemoved(position);
                            },
                            error -> Toast.makeText(context, "Error al eliminar talla", Toast.LENGTH_SHORT).show()
                    ) {
                        @Override
                        protected Map<String, String> getParams() {
                            Map<String, String> params = new HashMap<>();
                            params.put("id_talla", String.valueOf(idTalla));
                            return params;
                        }
                    };

                    Volley.newRequestQueue(context).add(request);
                })
                .setNegativeButton("Cancelar", null)
                .show();
    }
}
