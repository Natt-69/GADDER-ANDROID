package com.natalia.gadder;

import android.app.AlertDialog;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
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

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.io.IOException;

public class Perfil_Entrenador extends AppCompatActivity {

    private ImageView imgFotoPerfilEntrenador;
    private EditText edtNombreCompleto, edtDocumento, edtFechaNacimiento, edtDireccion, edtTelefono, edtCertificacion, edtExperiencia, edtCorreo;
    private Button btnCambiarFoto, btnGuardarCambios;
    private ActivityResultLauncher<Intent> galeriaLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_perfil_entrenador);

        imgFotoPerfilEntrenador = findViewById(R.id.imgFotoPerfilEntrenador);
        edtNombreCompleto = findViewById(R.id.edtNombreCompletoEntrenador);
        edtDocumento = findViewById(R.id.edtDocumentoEntrenador);
        edtFechaNacimiento = findViewById(R.id.edtFechaNacimientoEntrenador);
        edtDireccion = findViewById(R.id.edtDireccionEntrenador);
        edtTelefono = findViewById(R.id.edtTelefonoEntrenador);
        edtCertificacion = findViewById(R.id.edtCertificacionEntrenador);
        edtExperiencia = findViewById(R.id.edtExperienciaEntrenador);
        edtCorreo = findViewById(R.id.edtCorreoEntrenador);
        btnCambiarFoto = findViewById(R.id.btnCambiarFotoEntrenador);
        btnGuardarCambios = findViewById(R.id.btnGuardarCambiosEntrenador);

        // Recibir datos
        Intent intent = getIntent();
        if (intent != null) {
            edtNombreCompleto.setText(intent.getStringExtra("nombre"));
            edtDocumento.setText(intent.getStringExtra("documento"));
            edtFechaNacimiento.setText(intent.getStringExtra("fechaNacimiento"));
            edtDireccion.setText(intent.getStringExtra("direccion"));
            edtTelefono.setText(intent.getStringExtra("telefono"));
            edtCertificacion.setText(intent.getStringExtra("certificacion"));
            edtExperiencia.setText(intent.getStringExtra("experiencia"));
            edtCorreo.setText(intent.getStringExtra("correo"));
        }

        // Lanzador para galería
        galeriaLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Uri imagenUri = result.getData().getData();
                        try {
                            Bitmap bitmap = MediaStore.Images.Media.getBitmap(getContentResolver(), imagenUri);
                            imgFotoPerfilEntrenador.setImageBitmap(bitmap);
                        } catch (IOException e) {
                            Toast.makeText(this, "Error al cargar imagen", Toast.LENGTH_SHORT).show();
                        }
                    }
                }
        );

        btnCambiarFoto.setOnClickListener(v -> {
            Intent intentGaleria = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            galeriaLauncher.launch(intentGaleria);
        });

        btnGuardarCambios.setOnClickListener(v -> guardarDatos());

        // header perfiles
        View header = findViewById(R.id.includeHeaderPerfil);
        ImageView menuOpciones = header.findViewById(R.id.menuOpciones);
        ImageView menuSalir = header.findViewById(R.id.ic_Salir);

        // menu de navegacion
        menuOpciones.setOnClickListener(v -> {
            PopupMenu popup = new PopupMenu(this, v, Gravity.START);
            popup.getMenuInflater().inflate(R.menu.opciones_menu, popup.getMenu());

            popup.setOnMenuItemClickListener(item -> {
                int id = item.getItemId();
                if (id == R.id.menu_equipo) {
                    startActivity(new Intent(Perfil_Entrenador.this, EquipoEntrenador.class));
                } else if (id == R.id.menu_lesiones) {
                    startActivity(new Intent(Perfil_Entrenador.this, LesionesDespues.class));
                } else if (id == R.id.menu_plan) {
                    startActivity(new Intent(Perfil_Entrenador.this, PlanEntrenamientoE.class));
                } else if (id == R.id.menu_eval) {
                    startActivity(new Intent(Perfil_Entrenador.this, EvaluacionesEntrenador.class));
                } else if (id == R.id.menu_asistencia) {
                    startActivity(new Intent(Perfil_Entrenador.this, AsistenciaEntrenador.class));
                }
                return true;
            });

            popup.show();
        });

        //boton de salir con la alerta incluido
        menuSalir.setOnClickListener(v -> {
            AlertDialog dialog = new AlertDialog.Builder(this, R.style.CustomDialogStyle)
                    .setTitle("Cerrar sesión")
                    .setMessage("¿Estás segur@ que deseas cerrar sesión?")
                    .setPositiveButton("Salir", new DialogInterface.OnClickListener() {
                        @Override
                        public void onClick(DialogInterface dialogInterface, int which) {
                            Perfil_Entrenador.this.cerrarSesion();
                        }
                    })
                    .setNegativeButton("Cancelar", null)
                    .setIcon(R.drawable.ic_salirp)
                    .create();

            //estilos para la alerta de cerrar sesión
            dialog.setOnShowListener(dialogInterface -> {
                Button btnSalir = dialog.getButton(AlertDialog.BUTTON_POSITIVE);
                btnSalir.setBackgroundResource(R.drawable.alertabtnsalir);
                btnSalir.setTextColor(getResources().getColor(android.R.color.black));
            });

            dialog.show();
        });

    }

    private void guardarDatos() {
        String nombre = edtNombreCompleto.getText().toString();
        String documento = edtDocumento.getText().toString();
        String fecha = edtFechaNacimiento.getText().toString();
        String direccion = edtDireccion.getText().toString();
        String telefono = edtTelefono.getText().toString();
        String certificacion = edtCertificacion.getText().toString();
        String experiencia = edtExperiencia.getText().toString();
        String correo = edtCorreo.getText().toString();

        Toast.makeText(this, "Cambios capturados para: " + nombre, Toast.LENGTH_SHORT).show();
    }
    private void cerrarSesion() {
        Intent intent = new Intent(this, Home.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        Toast.makeText(this, "Sesión cerrada", Toast.LENGTH_SHORT).show();
    }
}
