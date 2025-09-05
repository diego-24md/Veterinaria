package com.example.veterinaria;

import android.content.DialogInterface;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonObjectRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONException;
import org.json.JSONObject;

public class Buscar extends AppCompatActivity {
    EditText edtIdBuscado, edtNombre, edtTipo, edtRaza, edtColor, edtPeso, edtGenero;
    Button btnBuscarMascota, btnActualizarMascota, btnEliminarMascota;

    private final String URL = "http://192.168.101.8:3000/mascotas/";

    RequestQueue requestQueue; //Cola de pedido

    private void loadUI(){
        edtIdBuscado = findViewById(R.id.edtIdBuscado);
        edtNombre = findViewById(R.id.edtNombre);
        edtTipo = findViewById(R.id.edtTipo);
        edtRaza = findViewById(R.id.edtRaza);
        edtColor = findViewById(R.id.edtColor);
        edtPeso = findViewById(R.id.edtPeso);
        edtGenero = findViewById(R.id.edtGenero);

        btnBuscarMascota = findViewById(R.id.btnBuscarMascota);
        btnActualizarMascota = findViewById(R.id.btnActualizarMascota);
        btnEliminarMascota = findViewById(R.id.btnEliminarMascota);
    }
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_buscar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (View v, WindowInsetsCompat insets) -> {
            // Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            // v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        loadUI();

        btnBuscarMascota.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                searchById();
            }
        });

        btnActualizarMascota.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                confirmUpdate();
            }
        });

        btnEliminarMascota.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                deleteMascot();
            }
        });
    } //onCreate

    private void formClear() {
        edtNombre.setText("");
        edtTipo.setText("");
        edtRaza.setText("");
        edtColor.setText("");
        edtPeso.setText("");
        edtGenero.setText("");
    }

    private void confirmUpdate() {
        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setTitle("Mantenimiento vehículo");
        dialog.setMessage("¿Procedemos con la actualización?");
        dialog.setCancelable(false);

        dialog.setNegativeButton("Cancelar", null);

        dialog.setPositiveButton("Aceptar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                updateMascot();
            }
        });

        dialog.show();
    }

    private void updateMascot(){
        //1.- Canal de comunicación
        requestQueue = Volley.newRequestQueue(this);

        //2.- JSON a enviar (BODY)
        JSONObject jsonObject = new JSONObject();

        try {
            jsonObject.put("nombre", edtNombre.getText().toString().trim());
            jsonObject.put("tipo", edtTipo.getText().toString().trim());
            jsonObject.put("raza", edtRaza.getText().toString().trim());
            jsonObject.put("color", edtColor.getText().toString().trim());
            jsonObject.put("peso", edtPeso.getText().toString().trim());
            jsonObject.put("genero", edtGenero.getText().toString().trim());
        }catch (JSONException e){
            Log.e("Error JSON: ", e.toString());
        }

        //3.- Solicitud (utilizará JSON)
        String endPoint = URL + edtIdBuscado.getText().toString();
        JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                Request.Method.PUT,
                endPoint,
                jsonObject,
                new Response.Listener<JSONObject>() {
                    @Override
                    public void onResponse(JSONObject jsonObject) {
                        Toast.makeText(getApplicationContext(), "Actualizado Correctamente", Toast.LENGTH_LONG).show();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError volleyError) {
                        //Motivos:
                        //1.- Problemas en el WS
                        //2.- El ID enviado NO existe
                        Toast.makeText(getApplicationContext(), "No se pudo actualizar", Toast.LENGTH_LONG).show();
                    }
                }
        );

        //4.- Enviamos la solicitud
        requestQueue.add(jsonObjectRequest);
    }

    private void confirmDelete() {
        AlertDialog.Builder dialog = new AlertDialog.Builder(this);
        dialog.setTitle("Eliminar mascota");
        dialog.setMessage("¿Estás seguro de que deseas eliminar esta mascota?");
        dialog.setCancelable(false);

        dialog.setNegativeButton("Cancelar", null);

        dialog.setPositiveButton("Eliminar", new DialogInterface.OnClickListener() {
            @Override
            public void onClick(DialogInterface dialog, int which) {
                deleteMascot();
            }
        });

        dialog.show();
    }

    private void deleteMascot(){
        String idmascota = edtIdBuscado.getText().toString().trim();

        if (idmascota.isEmpty()){
            edtIdBuscado.setError("Escriba el ID");
            edtIdBuscado.requestFocus();
        } else {
            //1.- Canal de comunicación
            requestQueue = Volley.newRequestQueue(this);
            String endPoint = URL + idmascota;

            //2.- Solicitud DELETE
            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                    Request.Method.DELETE,
                    endPoint,
                    null,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject response) {
                            Toast.makeText(getApplicationContext(), "Mascota eliminada correctamente", Toast.LENGTH_LONG).show();
                            formClear();
                            edtIdBuscado.setText("");
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError error) {
                            Toast.makeText(getApplicationContext(), "No se pudo eliminar", Toast.LENGTH_LONG).show();
                        }
                    }
            );

            //3.- Enviamos la solicitud
            requestQueue.add(jsonObjectRequest);
        }
    }


    private void searchById(){
        String idmascota = edtIdBuscado.getText().toString().trim();

        if (idmascota.isEmpty()){
            edtIdBuscado.setError("Escriba el ID");
            edtIdBuscado.requestFocus();
        } else{
            //1.- Canal de comunicación
            requestQueue = Volley.newRequestQueue(this);
            String endPoint = URL + idmascota;

            //2.- Solicitud
            JsonObjectRequest jsonObjectRequest = new JsonObjectRequest(
                    Request.Method.GET,
                    endPoint,
                    null,
                    new Response.Listener<JSONObject>() {
                        @Override
                        public void onResponse(JSONObject jsonObject) {
                            //Log.d("Respuesta WS:", jsonObject.toString());
                            try {
                                edtNombre.setText(jsonObject.getString("nombre"));
                                edtTipo.setText(jsonObject.getString("tipo"));
                                edtRaza.setText(jsonObject.getString("raza"));
                                edtColor.setText(jsonObject.getString("color"));
                                edtPeso.setText(jsonObject.getString("peso"));
                                edtGenero.setText(jsonObject.getString("genero"));
                            }catch (JSONException e){
                                Log.e("Error JSON: ", e.toString());
                            }
                        }
                    },
                    new Response.ErrorListener() {
                        @Override
                        public void onErrorResponse(VolleyError volleyError) {
                            //Log.e("Error WS", volleyError.toString());
                            formClear();
                            edtIdBuscado.requestFocus();
                            Toast.makeText(getApplicationContext(), "No existe la mascota", Toast.LENGTH_LONG).show();
                        }
                    }
            );

            //3.- Envío de la solicitud
            requestQueue.add(jsonObjectRequest);
        }
    }//searchById


}
