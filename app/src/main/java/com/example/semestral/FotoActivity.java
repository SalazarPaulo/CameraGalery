package com.example.semestral;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

/*
Davis, Viviana 3-750-919
\nGonzalez, Joana 3-750-2102
\nLorenzo, Karen 8-987-1459
\nHincapie, Juan E-8-193744
\nSalazar, Pedro 8-937-444</string>
 * */

/*
 * Pantalla para mostrar una foto seleccionada, con opciones para eliminarla, cambiar su título o regresar a la galería.
 */
public class FotoActivity extends AppCompatActivity {
    TextView idFoto2, tituloFoto2, fechaFoto2; // Campos para mostrar los detalles de la foto.
    ImageView imageViewFoto2; // Imagen de la foto seleccionada.
    Button btnRegresar, btnEliminar, btnGuardar; // Botones para regresar, eliminar y guardar cambios.

    Bitmap fotoBitmap; // Imagen de la foto seleccionada.
    String id, titulo, fecha; // Datos de la foto.
    int idDb = 0; // ID de la foto en la base de datos.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_foto);

        // Inicializamos la base de datos.
        DbFotos dbFotos = new DbFotos(FotoActivity.this);

        // Vinculamos las vistas del layout con las variables.
        idFoto2 = findViewById(R.id.idFoto2);
        tituloFoto2 = findViewById(R.id.tituloFoto2);
        fechaFoto2 = findViewById(R.id.fechaFoto2);
        imageViewFoto2 = findViewById(R.id.imageViewFoto2);
        btnRegresar = findViewById(R.id.btnRegresar);
        btnEliminar = findViewById(R.id.btnEliminar);
        btnGuardar = findViewById(R.id.btnGuardar);

        // Obtenemos los datos enviados desde la galería.
        obtenerDatos();

        // Mostramos los datos en la pantalla.
        fijarDatos();

        // Botón para guardar los cambios en el título.
        btnGuardar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nuevoTitulo = tituloFoto2.getText().toString();
                if (dbFotos.actualizarFoto(idDb, nuevoTitulo)) {
                    Toast.makeText(FotoActivity.this, "El título ha sido cambiado", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(FotoActivity.this, "No se pudo actualizar la foto", Toast.LENGTH_LONG).show();
                }
            }
        });

        // Botón para eliminar la foto seleccionada.
        btnEliminar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (dbFotos.eliminarFoto(idDb)) {
                    regresarGaleria();
                    Toast.makeText(FotoActivity.this, "La foto nro " + idDb + " fue eliminada", Toast.LENGTH_LONG).show();
                } else {
                    Toast.makeText(FotoActivity.this, "No se pudo eliminar la foto", Toast.LENGTH_LONG).show();
                }
            }
        });

        // Botón para regresar a la galería.
        btnRegresar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                regresarGaleria();
            }
        });
    }

    // Obtiene los datos enviados desde la galería.
    private void obtenerDatos() {
        if (getIntent().hasExtra("ID") && getIntent().hasExtra("Foto") && getIntent().hasExtra("Titulo") && getIntent().hasExtra("Fecha")) {
            fotoBitmap = BitmapFactory.decodeFile(getIntent().getStringExtra("Foto"));

            idDb = Integer.parseInt(getIntent().getStringExtra("ID"));
            id = getIntent().getStringExtra("ID");
            titulo = getIntent().getStringExtra("Titulo");
            fecha = getIntent().getStringExtra("Fecha");
        } else {
            Toast.makeText(this, "No hay datos", Toast.LENGTH_SHORT).show();
        }
    }

    // Muestra los datos de la foto en los campos correspondientes.
    private void fijarDatos() {
        idFoto2.setText(id);
        tituloFoto2.setText(titulo);
        fechaFoto2.setText(fecha);
        imageViewFoto2.setImageBitmap(fotoBitmap);
    }

    // Regresa a la galería.
    private void regresarGaleria() {
        Intent regresarGaleria = new Intent(this, GaleriaActivity.class);
        startActivity(regresarGaleria);
    }
}
