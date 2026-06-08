package com.example.semestral;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

/*
Davis, Viviana 3-750-919
\nGonzalez, Joana 3-750-2102
\nLorenzo, Karen 8-987-1459
\nHincapie, Juan E-8-193744
\nSalazar, Pedro 8-937-444</string>
 * */

/*
 * Esta actividad muestra una lista de fotos almacenadas en la base de datos.
 * Se vincula con ListaFotosAdapter para manejar el RecyclerView.
 */
public class GaleriaActivity extends AppCompatActivity {

    RecyclerView listaFotos; // RecyclerView para mostrar la lista de fotos.
    ArrayList<Fotos> listaArrayFotos; // Lista que contiene los datos de las fotos.
    DbFotos dbFotos; // Clase para interactuar con la base de datos.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_galeria);

        // Inicializamos la base de datos para obtener las fotos almacenadas.
        dbFotos = new DbFotos(GaleriaActivity.this);

        // Vinculamos el RecyclerView del layout con su referencia en el código.
        listaFotos = findViewById(R.id.listaFotos);

        // Configuramos el RecyclerView para mostrar las fotos al cargar la actividad.
        setListView();
    }

    // Método del ciclo de vida que se ejecuta al volver a la actividad.
    @Override
    protected void onStart() {
        super.onStart();
        // Volvemos a cargar la lista de fotos para asegurarnos de que esté actualizada.
        setListView();
    }

    // Este método configura el RecyclerView para mostrar la lista de fotos.
    private void setListView() {
        // Asignamos un LinearLayoutManager para manejar la disposición vertical de la lista.
        listaFotos.setLayoutManager(new LinearLayoutManager(this));

        // Inicializamos la lista de fotos obtenida desde la base de datos.
        listaArrayFotos = new ArrayList<>();

        // Creamos un adaptador personalizado, pasándole el contexto y la lista de fotos.
        ListaFotosAdapter adapter = new ListaFotosAdapter(this, dbFotos.mostrarFotos());

        // Asociamos el adaptador al RecyclerView para mostrar los datos.
        listaFotos.setAdapter(adapter);
    }
}
