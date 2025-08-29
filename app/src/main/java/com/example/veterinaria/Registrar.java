package com.example.veterinaria;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Registrar extends AppCompatActivity {

    EditText txtNombre, txtTipo, txtRaza, txtColor, txtPeso, txtGenero;
    Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registrar);

        // Referencias a los EditText en el layout
        txtNombre = findViewById(R.id.edtNombre);
        txtTipo   = findViewById(R.id.edtTipo);
        txtRaza   = findViewById(R.id.edtRaza);
        txtColor  = findViewById(R.id.edtColor);
        txtPeso   = findViewById(R.id.edtPeso);
        txtGenero = findViewById(R.id.edtGenero);

        btnRegistrar = findViewById(R.id.btnGuardar);

        btnRegistrar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nombre = txtNombre.getText().toString();
                String tipo   = txtTipo.getText().toString();
                String raza   = txtRaza.getText().toString();
                String color  = txtColor.getText().toString();
                String peso   = txtPeso.getText().toString();
                String genero = txtGenero.getText().toString();

                if (nombre.isEmpty() || tipo.isEmpty() || raza.isEmpty() || color.isEmpty() || peso.isEmpty() || genero.isEmpty()) {
                    Toast.makeText(Registrar.this, "Complete todos los campos", Toast.LENGTH_SHORT).show();
                } else {
                    // Aquí iría la lógica de guardar los datos en la BD
                    // Igual que el ejemplo de Autos de tu profe
                    Toast.makeText(Registrar.this,
                            "Mascota registrada:\n" +
                                    "Nombre: " + nombre + "\n" +
                                    "Tipo: " + tipo + "\n" +
                                    "Raza: " + raza + "\n" +
                                    "Color: " + color + "\n" +
                                    "Peso: " + peso + "\n" +
                                    "Género: " + genero,
                            Toast.LENGTH_LONG).show();

                    // Limpia los campos
                    txtNombre.setText("");
                    txtTipo.setText("");
                    txtRaza.setText("");
                    txtColor.setText("");
                    txtPeso.setText("");
                    txtGenero.setText("");
                }
            }
        });
    }
}
