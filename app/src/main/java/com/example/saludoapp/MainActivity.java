package com.example.saludoapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    // 1. Declaramos las variables
    EditText etNombre;
    Button btnSaludar;
    TextView tvResultado;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 2. Enlazamos las variables con los componentes del diseño (XML)
        etNombre = findViewById(R.id.etNombre);
        btnSaludar = findViewById(R.id.btnSaludar);
        tvResultado = findViewById(R.id.tvResultado);

        // 3. Programamos el evento del botón
        btnSaludar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                // Obtenemos el texto que el usuario escribió
                String nombreUsuario = etNombre.getText().toString();

                // Verificamos que no esté vacío
                if (!nombreUsuario.isEmpty()) {
                    // Creamos el mensaje
                    String mensaje = "¡Hola, " + nombreUsuario + "! Bienvenido a Android.";
                    tvResultado.setText(mensaje);
                    etNombre.setText("");

                    // Mostramos el mensaje en el TextView
                    tvResultado.setText(mensaje);
                } else {
                    // Si está vacío, mostramos una pequeña alerta (Toast)
                    Toast.makeText(MainActivity.this, "Por favor escribe un nombre", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
}