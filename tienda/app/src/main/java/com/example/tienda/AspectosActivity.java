package com.example.tienda;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import androidx.appcompat.app.AppCompatActivity;

public class AspectosActivity extends AppCompatActivity {

    private ImageButton logo, btnInicio, btnProducto;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_aspectos);

        logo = findViewById(R.id.logo);
        btnInicio = findViewById(R.id.btn_inicio);
        btnProducto = findViewById(R.id.btn_producto);

        logo.setOnClickListener(v -> {
            Intent intent = new Intent(AspectosActivity.this, LoginAdmin.class);
            startActivity(intent);
        });

        btnInicio.setOnClickListener(v -> {
            Intent intent = new Intent(AspectosActivity.this, MainActivity.class);
            startActivity(intent);
        });

        btnProducto.setOnClickListener(v -> {
            Intent intent = new Intent(AspectosActivity.this, Pro.class);
            startActivity(intent);
        });
    }
}
