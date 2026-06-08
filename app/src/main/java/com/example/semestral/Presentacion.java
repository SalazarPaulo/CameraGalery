package com.example.semestral;

import androidx.appcompat.app.AppCompatActivity;

import android.animation.ObjectAnimator;
import android.animation.AnimatorSet;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;

/*
Davis, Viviana 3-750-919
\nGonzalez, Joana 3-750-2102
\nLorenzo, Karen 8-987-1459
\nHincapie, Juan E-8-193744
\nSalazar, Pedro 8-937-444</string>
 * */

public class Presentacion extends AppCompatActivity {

    Button btn5; // Botón para iniciar la actividad principal.
    ImageView imagenYoda; // Imagen de Yoda que será animada.

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_presentacion);

        // Vinculamos el botón y la imagen desde el diseño XML.
        btn5 = findViewById(R.id.btninicio);
        imagenYoda = findViewById(R.id.img);

        // Creamos animaciones para movimiento en X e Y.
        ObjectAnimator moverX = ObjectAnimator.ofFloat(imagenYoda, "translationX", 0f, 10f, -10f, 0f);
        ObjectAnimator moverY = ObjectAnimator.ofFloat(imagenYoda, "translationY", 0f, -10f, 10f, 0f);

        // Configuramos la duración y repetición en cada animación.
        moverX.setDuration(4000);
        moverX.setRepeatCount(ObjectAnimator.INFINITE);
        moverX.setRepeatMode(ObjectAnimator.REVERSE);

        moverY.setDuration(4000);
        moverY.setRepeatCount(ObjectAnimator.INFINITE);
        moverY.setRepeatMode(ObjectAnimator.REVERSE);

        // Combinamos ambas animaciones en un AnimatorSet.
        AnimatorSet animacion = new AnimatorSet();
        animacion.playTogether(moverX, moverY);
        animacion.start();

        // Configuramos un listener para el botón que lleva a MainActivity.
        btn5.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intentMainActivity = new Intent(Presentacion.this, MainActivity.class);
                startActivity(intentMainActivity);
            }
        });
    }
}
