package com.example.semestral;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;

import androidx.annotation.Nullable;

import java.util.ArrayList;

/*
Davis, Viviana 3-750-919
\nGonzalez, Joana 3-750-2102
\nLorenzo, Karen 8-987-1459
\nHincapie, Juan E-8-193744
\nSalazar, Pedro 8-937-444</string>
 * */

/*
 * Clase que maneja las operaciones de la base de datos para la tabla "Fotos".
 * Incluye insertar, mostrar, eliminar y actualizar fotos.
 */
public class DbFotos extends DbHelper {
    Context context; // Contexto de la aplicación para acceder a la base de datos.

    // Constructor que inicializa el contexto y llama al constructor de DbHelper.
    public DbFotos(@Nullable Context context) {
        super(context);
        this.context = context;
    }

    // Inserta una nueva foto en la base de datos.
    public long insertarFoto(String rutaImagen, String tituloImagen) {
        long id = 0;

        try {
            DbHelper dbHelper = new DbHelper(context);
            SQLiteDatabase db = dbHelper.getWritableDatabase();

            ContentValues values = new ContentValues();
            values.put("RutaImagen", rutaImagen); // Ruta de la imagen.
            values.put("TituloImagen", tituloImagen); // Título de la imagen.

            // Inserta los valores en la tabla "Fotos".
            id = db.insert(TABLE_FOTOS, null, values);
        } catch (Exception ex) {
            ex.toString(); // Captura errores si ocurren.
        }
        return id; // Retorna el ID de la nueva foto o 0 si falló.
    }

    // Recupera todas las fotos de la base de datos.
    public ArrayList<Fotos> mostrarFotos() {
        DbHelper dbHelper = new DbHelper(context);
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        ArrayList<Fotos> listaFotos = new ArrayList<>();
        Fotos foto = null;

        // Realiza una consulta para obtener todos los registros de la tabla "Fotos".
        Cursor cursorFotos = db.rawQuery("SELECT * FROM " + TABLE_FOTOS, null);

        if (cursorFotos.moveToFirst()) {
            do {
                foto = new Fotos();
                foto.setID(cursorFotos.getInt(0)); // Obtiene el ID.
                foto.setRutaImagen(cursorFotos.getString(1)); // Obtiene la ruta de la imagen.
                foto.setFechaCreacion(cursorFotos.getString(2)); // Obtiene la fecha de creación.
                foto.setTituloImagen(cursorFotos.getString(3)); // Obtiene el título de la foto.
                listaFotos.add(foto); // Agrega la foto a la lista.
            } while (cursorFotos.moveToNext());
        }
        cursorFotos.close(); // Cierra el cursor para liberar recursos.
        return listaFotos; // Retorna la lista de fotos.
    }

    // Elimina una foto de la base de datos usando su ID.
    public boolean eliminarFoto(int id) {
        boolean correcto = false;

        DbHelper dbHelper = new DbHelper(context);
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        try {
            // Ejecuta la instrucción SQL para eliminar la foto.
            db.execSQL("DELETE FROM " + TABLE_FOTOS + " WHERE ID = '" + id + "'");
            correcto = true;
        } catch (Exception ex) {
            ex.toString(); // Captura errores si ocurren.
            correcto = false;
        } finally {
            db.close(); // Cierra la base de datos.
        }
        return correcto; // Retorna si la eliminación fue exitosa.
    }

    // Actualiza el título de una foto existente en la base de datos.
    public boolean actualizarFoto(int id, String nuevoTitulo) {
        boolean correcto = false;

        DbHelper dbHelper = new DbHelper(context);
        SQLiteDatabase db = dbHelper.getWritableDatabase();

        try {
            // Ejecuta la instrucción SQL para actualizar el título.
            db.execSQL("UPDATE " + TABLE_FOTOS + " SET TituloImagen = '" + nuevoTitulo + "' WHERE ID = '" + id + "'");
            correcto = true;
        } catch (Exception ex) {
            ex.toString(); // Captura errores si ocurren.
            correcto = false;
        } finally {
            db.close(); // Cierra la base de datos.
        }
        return correcto; // Retorna si la actualización fue exitosa.
    }
}
