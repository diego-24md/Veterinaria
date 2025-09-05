package com.example.veterinaria;

import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class Listar extends AppCompatActivity {

    ListView lstMascotas; //Contenedor donde será renderizado los datos
    private final String URL = "http://192.168.101.8:3000/mascotas"; //Constante
    RequestQueue requestQueue; //Cola de pedido (REFERENCIA)

    private void loadUI(){
        lstMascotas = findViewById(R.id.lstMascotas);
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_listar);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            //v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        loadUI();
        getData(); //Acceder a los datos del servicios - "GET"
    }

    private void getData(){
        //1. Habilitar canal de comunicación
        requestQueue = Volley.newRequestQueue(this);

        //2. ¿Qué tipo de dato espero obtener?
        //Opciones => Objeto JSON, Arreglo, Text, Binario (JPG). Rpta = ARRAY JSON
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                URL,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray jsonArray) {
                        Log.d("Datos recibidos:", jsonArray.toString());
                        renderData(jsonArray);
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError volleyError) {
                        Log.e("Error WS:", volleyError.toString());
                    }
                }
        );

        //3. Enviar la solicitud
        requestQueue.add(jsonArrayRequest);
    }

    /**
     * Este metodo renderiza los datos obtenidos por el Web Service en ListView
     */
    private void renderData(JSONArray mascotas){
        try{
            ArrayAdapter arrayAdapter;
            ArrayList<String> listaMascotas = new ArrayList<>();

            for (int i = 0; i < mascotas.length(); i++) {
                JSONObject jsonObject = mascotas.getJSONObject(i);

                String mascotaInfo = "Nombre: " + jsonObject.getString("nombre") +
                        "\nTipo: " + jsonObject.getString("tipo") +
                        "\nRaza: " + jsonObject.getString("raza") +
                        "\nColor: " + jsonObject.getString("color") +
                        "\nPeso: " + jsonObject.getString("peso") +
                        "\nGénero: " + jsonObject.getString("genero");

                listaMascotas.add(mascotaInfo);
            }

            //El adaptador recibe la lista y coloca cada elemento uno debajo de otro
            arrayAdapter = new ArrayAdapter(this, android.R.layout.simple_list_item_1, listaMascotas);
            lstMascotas.setAdapter(arrayAdapter);
        }catch (Exception error){
            Log.e("Error JSON recibido:", error.toString());
        }
    }
}

