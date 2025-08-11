package com.natalia.gadder;

import android.content.Intent;
import android.media.Image;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Registro extends AppCompatActivity {

    ImageView imgEntrenador, imgDeportista;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro);

        imgEntrenador = findViewById(R.id.imgEntrenador);
        imgDeportista = findViewById(R.id.imgDeportista);

        imgEntrenador.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent RegistroEntrenador = new Intent(Registro.this, RegistroEntrenador.class);
                startActivity(RegistroEntrenador);
            }
        });

        imgDeportista.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent RegistroDeportista = new Intent(Registro.this, RegistroDeportista.class);
                startActivity(RegistroDeportista);
            }
        });
    }
}