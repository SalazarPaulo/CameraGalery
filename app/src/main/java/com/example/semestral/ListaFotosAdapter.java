package com.example.semestral;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Locale;

/*
Davis, Viviana 3-750-919
\nGonzalez, Joana 3-750-2102
\nLorenzo, Karen 8-987-1459
\nHincapie, Juan E-8-193744
\nSalazar, Pedro 8-937-444</string>
 * */

/*
 * Este adaptador maneja los datos obtenidos de la base de datos para ser mostrados en el RecyclerView
 * de la actividad GaleriaActivity.
 */
public class ListaFotosAdapter extends RecyclerView.Adapter<ListaFotosAdapter.FotoViewHolder> {

    ArrayList<Fotos> listaFotos; // Lista de objetos "Fotos" que contiene la información a mostrar.
    Context context; // Contexto de la actividad desde donde se usa este adaptador.

    // Constructor que recibe el contexto y la lista de fotos desde la actividad GaleriaActivity.
    public ListaFotosAdapter(Context ct, ArrayList<Fotos> listaFotos) {
        this.listaFotos = listaFotos;
        context = ct;
    }

    @NonNull
    @Override
    public FotoViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Aquí inflamos el diseño de cada item en la lista (lista_item_foto.xml).
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.lista_item_foto, null, false);
        return new FotoViewHolder(view);
    }

    @Override
    public int getItemCount() {
        // Retorna la cantidad de elementos en la lista de fotos.
        return listaFotos.size();
    }

    // Clase interna que representa cada elemento de la lista y sus componentes.
    public class FotoViewHolder extends RecyclerView.ViewHolder {
        ImageView imageViewFoto; // Muestra la imagen asociada a cada elemento.
        TextView idFoto, tituloFoto, fechaFoto; // Muestra el ID, título y fecha de la foto.
        ConstraintLayout itemFoto; // Representa el layout del item para manejar eventos de clic.

        public FotoViewHolder(@NonNull View itemView) {
            super(itemView);

            // Asociamos las vistas del diseño XML con variables.
            idFoto = itemView.findViewById(R.id.idFoto);
            imageViewFoto = itemView.findViewById(R.id.imageViewFoto);
            tituloFoto = itemView.findViewById(R.id.tituloFoto);
            fechaFoto = itemView.findViewById(R.id.fechaFoto);
            itemFoto = itemView.findViewById(R.id.itemFoto);
        }
    }

    // Este método vincula los datos de la lista de fotos a las vistas del item en el RecyclerView.
    @Override
    public void onBindViewHolder(@NonNull ListaFotosAdapter.FotoViewHolder holder, int position) {
        // Aquí decodificamos la ruta de la imagen en un objeto Bitmap para mostrarla.
        Bitmap fotoBitmap = BitmapFactory.decodeFile(listaFotos.get(position).getRutaImagen());
        // Convertimos el ID de la foto a texto para mostrarlo.
        String id = String.valueOf(listaFotos.get(position).getID());

        // Asignamos los valores a las vistas del item.
        holder.idFoto.setText(id); // Mostramos el ID de la foto.
        holder.imageViewFoto.setImageBitmap(fotoBitmap); // Mostramos la imagen.
        holder.tituloFoto.setText(listaFotos.get(position).getTituloImagen()); // Mostramos el título.
        holder.fechaFoto.setText(listaFotos.get(position).getFechaCreacion()); // Mostramos la fecha de creación.

        // Configuramos un clic listener para cada item de la lista.
        holder.itemFoto.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Creamos un Intent para abrir FotoActivity y enviar los datos de la foto seleccionada.
                Intent intent = new Intent(context, FotoActivity.class);

                // Enviamos los datos necesarios de la foto seleccionada a través del Intent.
                intent.putExtra("ID", id);
                intent.putExtra("Foto", listaFotos.get(position).getRutaImagen());
                intent.putExtra("Titulo", listaFotos.get(position).getTituloImagen());
                intent.putExtra("Fecha", listaFotos.get(position).getFechaCreacion());

                // Iniciamos la actividad FotoActivity.
                context.startActivity(intent);
            }
        });
    }
}
