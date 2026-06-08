package com.example.semestral;

/*
Davis, Viviana 3-750-919
\nGonzalez, Joana 3-750-2102
\nLorenzo, Karen 8-987-1459
\nHincapie, Juan E-8-193744
\nSalazar, Pedro 8-937-444</string>
 * */

/*
 * Aquí definimos la estructura de una foto con sus datos.
 */
public class Fotos {
    private int ID; // El ID único de la foto.
    private String RutaImagen; // Dónde está guardada la imagen.
    private String FechaCreacion; // Cuándo se creó la foto.
    private String TituloImagen; // Nombre o título de la foto.

    // Para obtener y cambiar el ID.
    public int getID() {
        return ID;
    }

    public void setID(int ID) {
        this.ID = ID;
    }

    // Para obtener y cambiar la ruta de la imagen.
    public String getRutaImagen() {
        return RutaImagen;
    }

    public void setRutaImagen(String rutaImagen) {
        RutaImagen = rutaImagen;
    }

    // Para obtener y cambiar la fecha de creación.
    public String getFechaCreacion() {
        return FechaCreacion;
    }

    public void setFechaCreacion(String fechaCreacion) {
        FechaCreacion = fechaCreacion;
    }

    // Para obtener y cambiar el título de la imagen.
    public String getTituloImagen() {
        return TituloImagen;
    }

    public void setTituloImagen(String tituloImagen) {
        TituloImagen = tituloImagen;
    }
}
