package com.natalia.gadder;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegistroDeportista extends AppCompatActivity {

    private EditText edtNombre, edtDocumento, edtFechaNacimiento, edtDireccion, edtTelefono,
            edtEPS, edtDorsal, edtAlergias, edtContactoEmergencia, edtTelefonoEmergencia, edtCorreo;
    private Button btnRegistrar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_registro_deportista);

        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // Asociar EditText y Button con los IDs del XML
        edtNombre = findViewById(R.id.edtNombre);
        edtDocumento = findViewById(R.id.edtDocumento);
        edtFechaNacimiento = findViewById(R.id.edtFechaNacimiento);
        edtDireccion = findViewById(R.id.edtDireccion);
        edtTelefono = findViewById(R.id.edtTelefono);
        edtEPS = findViewById(R.id.edtEPS);
        edtDorsal = findViewById(R.id.edtDorsal);
        edtAlergias = findViewById(R.id.edtAlergias);
        edtContactoEmergencia = findViewById(R.id.edtContactoEmergencia);
        edtTelefonoEmergencia = findViewById(R.id.edtTelefonoEmergencia);
        edtCorreo = findViewById(R.id.edtCorreo); // Este campo deberías agregarlo al XML si aún no está

        btnRegistrar = findViewById(R.id.btnRegistrarDeportista);

        btnRegistrar.setOnClickListener(v -> {
            Intent intent = new Intent(this, PerfilDeportista.class);
            intent.putExtra("nombre", edtNombre.getText().toString());
            intent.putExtra("documento", edtDocumento.getText().toString());
            intent.putExtra("fechaNacimiento", edtFechaNacimiento.getText().toString());
            intent.putExtra("direccion", edtDireccion.getText().toString());
            intent.putExtra("telefono", edtTelefono.getText().toString());
            intent.putExtra("correo", edtCorreo.getText().toString());
            intent.putExtra("eps", edtEPS.getText().toString());
            intent.putExtra("dorsal", edtDorsal.getText().toString());
            intent.putExtra("alergias", edtAlergias.getText().toString());
            intent.putExtra("nombreContacto", edtContactoEmergencia.getText().toString());
            intent.putExtra("telefonoContacto", edtTelefonoEmergencia.getText().toString());
            startActivity(intent);
        });
    }
}