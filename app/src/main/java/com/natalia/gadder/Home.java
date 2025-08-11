package com.natalia.gadder;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Home extends AppCompatActivity {

    Button btnRegistrarse, btnIniciarSesion, btnEmpiezaAhora;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        btnRegistrarse = findViewById(R.id.btnRegistrarse);
        btnIniciarSesion = findViewById(R.id.btnIniciarSesion);
        btnEmpiezaAhora = findViewById(R.id.btnEmpiezaAhora);

        btnRegistrarse.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irRegistro = new Intent(Home.this, Registro.class);
                startActivity(irRegistro);
            }
        });

        btnIniciarSesion.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irInicioSesion= new Intent(Home.this, InicioSesion.class);
                startActivity(irInicioSesion);
            }
        });

        btnEmpiezaAhora.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent irEmpiezaAhora = new Intent(Home.this, Registro.class);
                startActivity(irEmpiezaAhora);
            }
        });

    }
}
