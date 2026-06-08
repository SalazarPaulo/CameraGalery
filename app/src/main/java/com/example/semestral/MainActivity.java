package com.example.semestral;

import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.FileProvider;

import android.content.Intent;
import android.database.sqlite.SQLiteDatabase;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.drawable.AnimationDrawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Environment;
import android.provider.MediaStore;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Toast;

import java.io.File;
import java.io.IOException;
import java.util.TimeZone;

/*
Davis, Viviana 3-750-919
\nGonzalez, Joana 3-750-2102
\nLorenzo, Karen 8-987-1459
\nHincapie, Juan E-8-193744
\nSalazar, Pedro 8-937-444</string>
 * */

public class MainActivity extends AppCompatActivity {
    Button btnCamara, btnGaleria;
    ImageView imageView;
    String rutaImagen;
    String tituloImagen;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Aquí establecemos la zona horaria predeterminada para toda la aplicación
        TimeZone.setDefault(TimeZone.getTimeZone("America/Panama"));

        // Configuración de animación de fondo. Usamos AnimationDrawable para un efecto visual en el layout.
        ConstraintLayout constraintLayout = findViewById(R.id.galeria);
        AnimationDrawable animationDrawable = (AnimationDrawable) constraintLayout.getBackground();
        animationDrawable.setEnterFadeDuration(2000); // Duración del fade de entrada
        animationDrawable.setExitFadeDuration(4000);  // Duración del fade de salida
        animationDrawable.start();

        // Aquí inicializamos y verificamos la creación de la base de datos.
        DbHelper dbHelper = new DbHelper(MainActivity.this);
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        if (db == null) {
            // Si la base de datos no se crea, mostramos un mensaje al usuario.
            Toast.makeText(this, "La galería no fue creada", Toast.LENGTH_LONG).show();
        }

        // Inicializamos los botones y el ImageView que usaremos en la interfaz.
        btnCamara = findViewById(R.id.btnCamara);
        btnGaleria = findViewById(R.id.btnGaleria);
        imageView = findViewById(R.id.imageView);

        // Configuramos el listener para abrir la cámara cuando se presione el botón "Camara".
        btnCamara.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                abrirCamara();
            }
        });

        // Configuramos el listener para abrir la actividad de galería al presionar el botón "Galeria".
        btnGaleria.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(MainActivity.this, GaleriaActivity.class);
                startActivity(intent);
            }
        });
    }

    // Este método se encarga de abrir la cámara del dispositivo.
    private void abrirCamara() {
        Intent intent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE); // Aquí especificamos que queremos usar la cámara.
        if (intent.resolveActivity(getPackageManager()) != null) {  // Verificamos que haya una aplicación que pueda manejar esta acción.
            File imagenArchivo = null;

            try {
                // Creamos un archivo temporal para almacenar la imagen capturada.
                imagenArchivo = crearImagen();
            } catch (IOException ex) {
                // Manejamos cualquier error al crear la imagen.
                Log.e("Error", ex.toString());
            }

            if (imagenArchivo != null) {
                // Generamos la URI necesaria para compartir la imagen con otras apps.
                Uri fotoUri = FileProvider.getUriForFile(this, "com.example.semestral_galeria.fileprovider", imagenArchivo);

                intent.putExtra(MediaStore.EXTRA_OUTPUT, fotoUri); // Especificamos la ubicación donde se guardará la imagen.
                startActivityForResult(intent, 1); // Lanzamos la cámara.
            }
        }
    }

    // Este método se llama cuando la actividad finaliza, como después de tomar una foto.
    @Override
    protected void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);

        if (requestCode == 1 && resultCode == RESULT_OK) {
            // Aquí guardamos la foto en la base de datos si se tomó correctamente.
            DbFotos dbFotos = new DbFotos(MainActivity.this);
            long id = dbFotos.insertarFoto(rutaImagen.toString(), tituloImagen.toString());

            if (id > 0) {
                // Informamos al usuario que la foto se guardó con éxito.
                Toast.makeText(this, "La foto se guardó en la galería", Toast.LENGTH_LONG).show();
            } else {
                // Mostramos un mensaje si no se pudo guardar la foto.
                Toast.makeText(this, "No se pudo guardar la foto en la galería", Toast.LENGTH_LONG).show();
            }

            // Aquí cargamos la foto recién tomada en el ImageView de la pantalla principal.
            Bitmap imageBitmap = BitmapFactory.decodeFile(rutaImagen);
            imageView.setImageBitmap(imageBitmap);
        }
    }

    // Este método crea un archivo temporal para almacenar la foto tomada por la cámara.
    private File crearImagen() throws IOException {
        // Generamos un nombre único para el archivo.
        String nombreImagen = "foto_";
        File directorio = getExternalFilesDir(Environment.DIRECTORY_PICTURES); // Aquí definimos el directorio donde se guardará.
        File imagen = File.createTempFile(nombreImagen, ".jpg", directorio); // Creamos el archivo temporal.

        // Guardamos la ruta absoluta y el nombre del archivo para uso posterior.
        rutaImagen = imagen.getAbsolutePath();
        tituloImagen = imagen.getName();
        return imagen; // Retornamos el archivo creado.
    }
}
