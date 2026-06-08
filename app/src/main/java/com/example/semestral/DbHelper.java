package com.example.semestral;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import androidx.annotation.Nullable;

/*
Davis, Viviana 3-750-919
\nGonzalez, Joana 3-750-2102
\nLorenzo, Karen 8-987-1459
\nHincapie, Juan E-8-193744
\nSalazar, Pedro 8-937-444</string>
 * */

/*
 * Clase que gestiona la base de datos llamada "Galeria" y la tabla "Fotos".
 */
public class DbHelper extends SQLiteOpenHelper {

    private static final int DATABASE_VERSION = 1; // Versión de la base de datos.
    private static final String DATABASE_NOMBRE = "Galeria"; // Nombre de la base de datos.
    public static final String TABLE_FOTOS = "Fotos"; // Nombre de la tabla.

    // Constructor para inicializar la base de datos.
    public DbHelper(@Nullable Context context) {
        super(context, DATABASE_NOMBRE, null, DATABASE_VERSION);
    }

    // Método que se ejecuta al crear la base de datos por primera vez.
    @Override
    public void onCreate(SQLiteDatabase db) {
        // Creamos la tabla "Fotos" con los campos necesarios.
        db.execSQL(String.format(
                "CREATE TABLE %s(" +
                        "ID INTEGER PRIMARY KEY AUTOINCREMENT, " + // ID único para cada foto.
                        "RutaImagen TEXT NOT NULL, " +             // Ruta donde se guarda la foto.
                        "FechaCreacion DATETIME DEFAULT CURRENT_TIMESTAMP, " + // Fecha de creación automática.
                        "TituloImagen TEXT NOT NULL)",            // Título de la foto.
                TABLE_FOTOS
        ));
    }

    // Método que se ejecuta cuando la base de datos necesita ser actualizada.
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        // Borramos la tabla existente si ya hay una versión anterior.
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_FOTOS);
        // Volvemos a crear la tabla desde cero.
        onCreate(db);
    }
}