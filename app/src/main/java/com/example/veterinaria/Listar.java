package com.example.veterinaria;

import android.app.Activity;
import android.os.Bundle;
import android.util.Log;
import android.widget.ArrayAdapter;
import android.widget.ListView;
import android.widget.Toast;

import com.android.volley.Request;
import com.android.volley.RequestQueue;
import com.android.volley.Response;
import com.android.volley.VolleyError;
import com.android.volley.toolbox.JsonArrayRequest;
import com.android.volley.toolbox.Volley;

import org.json.JSONArray;
import org.json.JSONObject;

import java.util.ArrayList;

public class Listar extends Activity {
    ListView listViewMascotas;
    JSONArray mascotas;
    ArrayAdapter<String> arrayAdapter;
    ArrayList<String> listaMascotas = new ArrayList<>();

    // 👉 Cambia la URL por tu endpoint real de mascotas
    String url = "http://192.168.101.8:3000/mascotas";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_listar);

        listViewMascotas = findViewById(R.id.listViewMascotas);

        getData();
    }

    private void getData() {
        // Petición al servidor
        JsonArrayRequest jsonArrayRequest = new JsonArrayRequest(
                Request.Method.GET,
                url,
                null,
                new Response.Listener<JSONArray>() {
                    @Override
                    public void onResponse(JSONArray response) {
                        mascotas = response;
                        renderData();
                    }
                },
                new Response.ErrorListener() {
                    @Override
                    public void onErrorResponse(VolleyError error) {
                        Log.e("Error Volley:", error.toString());
                        Toast.makeText(Listar.this, "Error al obtener datos", Toast.LENGTH_SHORT).show();
                    }
                }
        );

        // Agregar la petición a la cola
        RequestQueue requestQueue = Volley.newRequestQueue(this);
        requestQueue.add(jsonArrayRequest);
    }

    /**
     * Este método renderiza los datos obtenidos por el Web Service en el ListView
     */
    private void renderData() {
        try {
            listaMascotas.clear();

            for (int i = 0; i < mascotas.length(); i++) {
                JSONObject jsonObject = mascotas.getJSONObject(i);
                listaMascotas.add(
                        jsonObject.getString("nombre") + " - " +
                                jsonObject.getString("raza") + " (" +
                                jsonObject.getString("dueno") + ")"
                );
            }

            // El adaptador recibe la lista y coloca cada elemento en el ListView
            arrayAdapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, listaMascotas);
            listViewMascotas.setAdapter(arrayAdapter);

        } catch (Exception error) {
            Log.e("Error JSON recibido:", error.toString());
        }
    }
}
