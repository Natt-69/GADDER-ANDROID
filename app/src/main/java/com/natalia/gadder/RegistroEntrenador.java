package com.natalia.gadder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import androidx.appcompat.app.AppCompatActivity;

public class RegistroEntrenador extends AppCompatActivity {

    private EditText edtNombre, edtDocumento, edtFechaNacimiento, edtDireccion,
            edtTelefono, edtCertificacion, edtExperiencia, edtCorreo;
    private Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_registro_entrenador);

        // Enlazar campos según los IDs exactos en tu XML
        edtNombre = findViewById(R.id.edtNombre);
        edtDocumento = findViewById(R.id.edtDocumento);
        edtFechaNacimiento = findViewById(R.id.edtFechaNacimiento); // Falta el id, te lo marco abajo
        edtDireccion = findViewById(R.id.edtDireccion);
        edtTelefono = findViewById(R.id.edtTelefono);
        edtCertificacion = findViewById(R.id.edtCertificacio); // id correcto: edtCertificacio
        edtExperiencia = findViewById(R.id.edtExperiencia); // id correcto si lo agregaste
        edtCorreo = findViewById(R.id.edtCorreo);
        btnRegistrar = findViewById(R.id.btnRegistrarEntrenador);

        btnRegistrar.setOnClickListener(v -> {
            Intent intent = new Intent(RegistroEntrenador.this, Perfil_Entrenador.class);
            intent.putExtra("nombre", edtNombre.getText().toString());
            intent.putExtra("documento", edtDocumento.getText().toString());
            intent.putExtra("fechaNacimiento", edtFechaNacimiento.getText().toString());
            intent.putExtra("direccion", edtDireccion.getText().toString());
            intent.putExtra("telefono", edtTelefono.getText().toString());
            intent.putExtra("certificacion", edtCertificacion.getText().toString());
            intent.putExtra("experiencia", edtExperiencia.getText().toString());
            intent.putExtra("correo", edtCorreo.getText().toString());
            startActivity(intent);
        });
    }
}