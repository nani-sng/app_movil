package com.example.tienda;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ImageButton;
import android.widget.ImageView;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView logoAdmin;
    private ImageButton btnAspectos, btnProducto, btnHorarios, btnContactanos;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        logoAdmin = findViewById(R.id.logo);

        btnAspectos = findViewById(R.id.btn_aspectos);
        btnProducto = findViewById(R.id.btn_producto);

        logoAdmin.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, LoginAdmin.class);
            startActivity(intent);
        });

        btnAspectos.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AspectosActivity.class);
            startActivity(intent);
        });
        btnProducto.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Pro.class);
            startActivity(intent);
        });
    }
}
