package com.example.tienda;

import android.annotation.SuppressLint;
import android.app.ProgressDialog;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.text.InputType;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.android.volley.AuthFailureError;
import com.android.volley.RequestQueue;
import com.android.volley.toolbox.Volley;
import com.android.volley.Request;
import com.android.volley.toolbox.StringRequest;

import org.json.JSONException;
import org.json.JSONObject;

import java.util.HashMap;
import java.util.Map;

public class LoginUsuario extends AppCompatActivity {

    private EditText etUser, etPass;
    private Button btnLogin, btnRegistro;
    private ImageButton btnTogglePass, btnInicio, btnAspectos,btnpro;
    private boolean isPasswordVisible = false;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login_usuario);

        // Inputs
        etUser = findViewById(R.id.editUser);
        etPass = findViewById(R.id.editPass);

        // Botones de login y registro
        btnLogin = findViewById(R.id.btnLogin);
        btnRegistro = findViewById(R.id.button_reg);

        // Botón ojito
        btnTogglePass = findViewById(R.id.btnTogglePass);
        btnInicio = findViewById(R.id.btn_inicio);
        btnAspectos = findViewById(R.id.btn_aspectos);
        btnpro = findViewById(R.id.btn_productos);
        // Acción login
        btnLogin.setOnClickListener(v -> loginUsuario());

        btnRegistro.setOnClickListener(v -> {
            Intent intent = new Intent(LoginUsuario.this, NewUser.class);
            startActivity(intent);
        });

        btnTogglePass.setOnClickListener(v -> {
            if (isPasswordVisible) {
                etPass.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_PASSWORD);
            } else {
                etPass.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_VARIATION_VISIBLE_PASSWORD);
            }
            etPass.setSelection(etPass.getText().length());
            isPasswordVisible = !isPasswordVisible;
        });

        btnInicio.setOnClickListener(v -> {
            Intent intent = new Intent(LoginUsuario.this, MainActivity.class);
            startActivity(intent);
        });

        btnAspectos.setOnClickListener(v -> {
            Intent intent = new Intent(LoginUsuario.this, AspectosActivity.class);
            startActivity(intent);
        });
        btnpro.setOnClickListener(v -> {
            Intent intent = new Intent(LoginUsuario.this, Pro.class);
            startActivity(intent);
        });
    }

    private void loginUsuario() {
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
        progressDialog.setMessage("Validando usuario...");
        progressDialog.show();

        StringRequest request = new StringRequest(Request.Method.POST, Constantes.URL_LOGIN,
                response -> {
                    progressDialog.dismiss();
                    try {
                        JSONObject json = new JSONObject(response);
                        if (json.getString("estado").equals("ok")) {
                            int idUsuario = json.getInt("id_usuario");
                            String nombreUsuario = json.getString("nombre_usuario");

                            // Guardar en SharedPreferences
                            SharedPreferences prefs = getSharedPreferences("datos_usuario", MODE_PRIVATE);
                            SharedPreferences.Editor editor = prefs.edit();
                            editor.putInt("id_usuario", idUsuario);
                            editor.putString("nombre_usuario", nombreUsuario);
                            editor.apply();

                            Toast.makeText(this, "Bienvenido " + nombreUsuario, Toast.LENGTH_SHORT).show();

                            Intent intent = new Intent(LoginUsuario.this, VerProductos.class);
                            intent.putExtra("id_usuario", idUsuario);
                            intent.putExtra("nombre_usuario", nombreUsuario);
                            startActivity(intent);
                            finish();
                        } else {
                            Toast.makeText(this, "Credenciales incorrectas", Toast.LENGTH_SHORT).show();
                        }
                    } catch (JSONException e) {
                        e.printStackTrace();
                        Toast.makeText(this, "Error de respuesta", Toast.LENGTH_SHORT).show();
                    }
                },
                error -> {
                    progressDialog.dismiss();
                    Toast.makeText(this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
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
