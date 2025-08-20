package com.example.tienda;

import android.app.ProgressDialog;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.AuthFailureError;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;
import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;

import java.util.HashMap;
import java.util.Map;

public class LoginAdmin extends AppCompatActivity {

    private EditText etUser, etPass;
    private Button btnLogin;

    private static final String TAG = "LoginAdmin";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_admin); // Asegúrate que el layout tiene los IDs correctos

        etUser = findViewById(R.id.editUser);
        etPass = findViewById(R.id.editPass);
        btnLogin = findViewById(R.id.btnLogin);

        btnLogin.setOnClickListener(v -> loginAdmin());
    }

    private void loginAdmin() {
        String usuario = etUser.getText().toString().trim();
        String pass = etPass.getText().toString().trim();

        if (usuario.isEmpty()) {
            Toast.makeText(this, "Ingresa el usuario", Toast.LENGTH_SHORT).show();
            return;
        }
        if (pass.isEmpty()) {
            Toast.makeText(this, "Ingresa la contraseña", Toast.LENGTH_SHORT).show();
            return;
        }

        ProgressDialog progressDialog = new ProgressDialog(this);
        progressDialog.setMessage("Validando administrador...");
        progressDialog.setCancelable(false);
        progressDialog.show();

        StringRequest request = new StringRequest(Request.Method.POST, Constantes.URL_ADMIN,
                response -> {
                    progressDialog.dismiss();
                    String respTrim = response.trim();
                    Log.d(TAG, "Respuesta servidor: " + respTrim);

                    if (respTrim.equalsIgnoreCase("admin")) {
                        Toast.makeText(LoginAdmin.this, "Bienvenido administrador", Toast.LENGTH_SHORT).show();
                        startActivity(new Intent(LoginAdmin.this, productos.class));
                        finish();
                    } else if (respTrim.equalsIgnoreCase("Contraseña incorrecta")) {
                        Toast.makeText(LoginAdmin.this, "Contraseña incorrecta", Toast.LENGTH_SHORT).show();
                    } else if (respTrim.equalsIgnoreCase("Usuario no encontrado")) {
                        Toast.makeText(LoginAdmin.this, "Usuario no encontrado", Toast.LENGTH_SHORT).show();
                    } else {
                        Toast.makeText(LoginAdmin.this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show();
                        Log.w(TAG, "Respuesta inesperada: " + respTrim);
                    }
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(LoginAdmin.this, "Error de conexión: " + error.getMessage(), Toast.LENGTH_SHORT).show();
                    Log.e(TAG, "Error volley: ", error);
                }) {
            @Override
            protected Map<String, String> getParams() throws AuthFailureError {
                Map<String,String> params = new HashMap<>();
                params.put("usuario", usuario);
                params.put("pass", pass);
                return params;
            }
        };

        RequestQueue queue = Volley.newRequestQueue(this);
        queue.add(request);
    }
}
