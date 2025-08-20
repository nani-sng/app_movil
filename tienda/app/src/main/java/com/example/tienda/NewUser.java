package com.example.tienda;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.method.HideReturnsTransformationMethod;
import android.text.method.PasswordTransformationMethod;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.AuthFailureError;
import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.StringRequest;
import com.android.volley.toolbox.Volley;

import java.util.HashMap;
import java.util.Map;

public class NewUser extends AppCompatActivity implements View.OnClickListener {

    private EditText etNombre, etApellidos, etTelefono, etUsuario, etPass, etRepetirPass;
    private TextView tvTogglePass, tvToggleRepetir;
    private boolean isPassVisible = false;
    private boolean isRepetirVisible = false;
    private Button btnGuardar;
    private ProgressDialog progressDialog;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_new_user);

        etNombre = findViewById(R.id.et_nombre);
        etApellidos = findViewById(R.id.et_apellidos);
        etTelefono = findViewById(R.id.et_telefono);
        etUsuario = findViewById(R.id.et_usuario);
        etPass = findViewById(R.id.et_password);
        etRepetirPass = findViewById(R.id.et_repetir_password);

        tvTogglePass = findViewById(R.id.tv_toggle_password);
        tvToggleRepetir = findViewById(R.id.tv_toggle_repetir);

        btnGuardar = findViewById(R.id.btn_Guardar);
        progressDialog = new ProgressDialog(this);

        btnGuardar.setOnClickListener(this);

        // Toggle para contraseña
        tvTogglePass.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isPassVisible) {
                    etPass.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    tvTogglePass.setText("👁️");
                } else {
                    etPass.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    tvTogglePass.setText("🙈");
                }
                isPassVisible = !isPassVisible;
                etPass.setSelection(etPass.length());
            }
        });

        // Toggle para repetir contraseña
        tvToggleRepetir.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (isRepetirVisible) {
                    etRepetirPass.setTransformationMethod(PasswordTransformationMethod.getInstance());
                    tvToggleRepetir.setText("👁️");
                } else {
                    etRepetirPass.setTransformationMethod(HideReturnsTransformationMethod.getInstance());
                    tvToggleRepetir.setText("🙈");
                }
                isRepetirVisible = !isRepetirVisible;
                etRepetirPass.setSelection(etRepetirPass.length());
            }
        });
    }

    private void registroUser() {
        final String nombre = etNombre.getText().toString().trim();
        final String apellidos = etApellidos.getText().toString().trim();
        final String telefono = etTelefono.getText().toString().trim();
        final String usuario = etUsuario.getText().toString().trim();
        final String pass = etPass.getText().toString().trim();
        final String repetirPass = etRepetirPass.getText().toString().trim();

        if (TextUtils.isEmpty(nombre) || TextUtils.isEmpty(apellidos) || TextUtils.isEmpty(telefono)
                || TextUtils.isEmpty(usuario) || TextUtils.isEmpty(pass) || TextUtils.isEmpty(repetirPass)) {
            Toast.makeText(this, "Por favor, completa todos los campos", Toast.LENGTH_SHORT).show();
            return;
        }

        if (!pass.equals(repetirPass)) {
            Toast.makeText(this, "Las contraseñas no coinciden", Toast.LENGTH_SHORT).show();
            return;
        }

        progressDialog.setMessage("Procesando usuario...");
        progressDialog.show();

        StringRequest request = new StringRequest(Request.Method.POST, Constantes.URL_REGISTRO_USER,
                response -> {
                    progressDialog.dismiss();
                    if (response.equalsIgnoreCase("Datos insertados[]")) {
                        Toast.makeText(NewUser.this, "Datos insertados", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(NewUser.this, LoginUsuario.class));
                        finish();
                    } else {
                        Toast.makeText(NewUser.this, response, Toast.LENGTH_SHORT).show();
                        Toast.makeText(NewUser.this, "No se puede insertar", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(NewUser.this, error.getMessage(), Toast.LENGTH_SHORT).show();
                }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String, String> params = new HashMap<>();
                params.put("nombre", nombre);
                params.put("apellidos", apellidos);
                params.put("telefono", telefono);
                params.put("usuario", usuario);
                params.put("pass", pass);
                return params;
            }
        };

        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(request);
    }

    @Override
    public void onClick(View v) {
        if (v == btnGuardar) {
            registroUser();
        }
    }
}
