package com.natalia.gadder;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.SharedPreferences;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.Gravity;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.PopupMenu;
import android.widget.Toast;

import androidx.annotation.Nullable;
import androidx.core.content.ContextCompat;

public class PerfilDeportista extends Activity {

    private static final int PICK_IMAGE_REQUEST = 1;
    private static final String PREFS_NAME = "PerfilDeportistaPrefs";

    private ImageView imgFotoPerfil;
    private EditText edtNombreCompleto, edtDocumento, edtFechaNacimiento, edtDireccion,
            edtTelefono, edtCorreo, edtEPS, edtDorsal, edtAlergias,
            edtNombreContacto, edtTelefonoContacto;
    private Button btnCambiarFoto, btnGuardarCambios;

    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_deportista);

        sharedPreferences = getSharedPreferences(PREFS_NAME, MODE_PRIVATE);

        imgFotoPerfil = findViewById(R.id.imgFotoPerfil);
        edtNombreCompleto = findViewById(R.id.edtNombreCompleto);
        edtDocumento = findViewById(R.id.edtDocumento);
        edtFechaNacimiento = findViewById(R.id.edtFechaNacimiento);
        edtDireccion = findViewById(R.id.edtDireccion);
        edtTelefono = findViewById(R.id.edtTelefono);
        edtCorreo = findViewById(R.id.edtCorreo);
        edtEPS = findViewById(R.id.edtEPS);
        edtDorsal = findViewById(R.id.edtDorsal);
        edtAlergias = findViewById(R.id.edtAlergias);
        edtNombreContacto = findViewById(R.id.edtNombreContacto);
        edtTelefonoContacto = findViewById(R.id.edtTelefonoContacto);
        btnCambiarFoto = findViewById(R.id.btnCambiarFoto);
        btnGuardarCambios = findViewById(R.id.btnGuardarCambios);

        cargarDatosGuardados();

        if (sharedPreferences.getString("nombre", null) == null) {
            edtNombreCompleto.setText(getIntent().getStringExtra("nombre"));
            edtDocumento.setText(getIntent().getStringExtra("documento"));
            edtFechaNacimiento.setText(getIntent().getStringExtra("fechaNacimiento"));
            edtDireccion.setText(getIntent().getStringExtra("direccion"));
            edtTelefono.setText(getIntent().getStringExtra("telefono"));
            edtCorreo.setText(getIntent().getStringExtra("correo"));
            edtEPS.setText(getIntent().getStringExtra("eps"));
            edtDorsal.setText(getIntent().getStringExtra("dorsal"));
            edtAlergias.setText(getIntent().getStringExtra("alergias"));
            edtNombreContacto.setText(getIntent().getStringExtra("nombreContacto"));
            edtTelefonoContacto.setText(getIntent().getStringExtra("telefonoContacto"));
        }

        btnCambiarFoto.setOnClickListener(v -> {
            Intent pickIntent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(pickIntent, PICK_IMAGE_REQUEST);
        });

        btnGuardarCambios.setOnClickListener(v -> guardarCambios());

        // ========================
        // LÓGICA DEL HEADER
        // ========================
        View header = findViewById(R.id.includeHeaderPerfil);
        ImageView menuOpciones = header.findViewById(R.id.menuOpciones);
        ImageView menuSalir = header.findViewById(R.id.ic_Salir);

        //menu de navegacion
        menuOpciones.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(this, v, Gravity.START);
            popup.getMenuInflater().inflate(R.menu.opciones_menu, popup.getMenu());

            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.menu_equipo) {
                    startActivity(new Intent(PerfilDeportista.this, EquipoDeportista.class));
                } else if (id == R.id.menu_lesiones) {
                    startActivity(new Intent(PerfilDeportista.this, VistaLesionesDep.class));
                } else if (id == R.id.menu_plan) {
                    startActivity(new Intent(PerfilDeportista.this, PlanEntrenamientoDep.class));
                } else if (id == R.id.menu_eval) {
                    startActivity(new Intent(PerfilDeportista.this, EvaluacionesDeportista.class));
                } else if (id == R.id.menu_asistencia) {
                    startActivity(new Intent(PerfilDeportista.this, AsistenciaDeportista.class));
                }
                return true;
            });

            popup.show();
        });

        //boton de salir con la alerta incluido
        menuSalir.setOnClickListener(v -> {
            AlertDialog dialog = new AlertDialog.Builder(this, R.style.CustomDialogStyle)
                    .setTitle("Cerrar sesión")
                    .setMessage("¿Estás segura que deseas cerrar sesión?")
                    .setPositiveButton("Salir", (dialogInterface, which) -> cerrarSesion())
                    .setNegativeButton("Cancelar", null)
                    .setIcon(R.drawable.ic_salirp)
                    .create();

            dialog.show();

            Button btnSalir = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
            if (btnSalir != null) {
                btnSalir.setBackgroundResource(R.drawable.alertabtnsalir);
                btnSalir.setTextColor(ContextCompat.getColor(this, android.R.color.white));
            }
        });
    }

    private void guardarCambios() {
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("nombre", edtNombreCompleto.getText().toString());
        editor.putString("documento", edtDocumento.getText().toString());
        editor.putString("fechaNacimiento", edtFechaNacimiento.getText().toString());
        editor.putString("direccion", edtDireccion.getText().toString());
        editor.putString("telefono", edtTelefono.getText().toString());
        editor.putString("correo", edtCorreo.getText().toString());
        editor.putString("eps", edtEPS.getText().toString());
        editor.putString("dorsal", edtDorsal.getText().toString());
        editor.putString("alergias", edtAlergias.getText().toString());
        editor.putString("nombreContacto", edtNombreContacto.getText().toString());
        editor.putString("telefonoContacto", edtTelefonoContacto.getText().toString());
        editor.apply();
    }

    private void cargarDatosGuardados() {
        edtNombreCompleto.setText(sharedPreferences.getString("nombre", ""));
        edtDocumento.setText(sharedPreferences.getString("documento", ""));
        edtFechaNacimiento.setText(sharedPreferences.getString("fechaNacimiento", ""));
        edtDireccion.setText(sharedPreferences.getString("direccion", ""));
        edtTelefono.setText(sharedPreferences.getString("telefono", ""));
        edtCorreo.setText(sharedPreferences.getString("correo", ""));
        edtEPS.setText(sharedPreferences.getString("eps", ""));
        edtDorsal.setText(sharedPreferences.getString("dorsal", ""));
        edtAlergias.setText(sharedPreferences.getString("alergias", ""));
        edtNombreContacto.setText(sharedPreferences.getString("nombreContacto", ""));
        edtTelefonoContacto.setText(sharedPreferences.getString("telefonoContacto", ""));
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == RESULT_OK && data != null) {
            Uri imageUri = data.getData();
            imgFotoPerfil.setImageURI(imageUri);
        }
    }

    private void cerrarSesion() {
        Intent intent = new Intent(this, Home.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show();
    }
}
