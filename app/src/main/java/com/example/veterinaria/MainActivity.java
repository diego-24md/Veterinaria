package com.example.veterinaria;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    Button btnRegistrar, btnListar, btnBuscar;

    private void loadUI() {
        btnRegistrar = findViewById(R.id.btnRegistrar);
        btnListar = findViewById(R.id.btnListar);
        btnBuscar = findViewById(R.id.btnBuscar); // 👈 Nuevo botón
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        loadUI();

        btnRegistrar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Registrar.class);
            startActivity(intent);
        });

        btnListar.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, Listar.class);
            startActivity(intent);
        });

        btnBuscar.setOnClickListener(v -> {  // 👈 Nuevo listener
            Intent intent = new Intent(MainActivity.this, Buscar.class);
            startActivity(intent);
        });
    }
}
