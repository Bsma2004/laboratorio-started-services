package co.edu.unipiloto.startedservicesapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    Button btnIniciarServicio;
    Button btnDetenerServicio;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        btnIniciarServicio = findViewById(R.id.btnIniciarServicio);
        btnDetenerServicio = findViewById(R.id.btnDetenerServicio);

        btnIniciarServicio.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Servicio iniciado",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(
                    MainActivity.this,
                    MiServicio.class);

            startService(intent);
        });

        btnDetenerServicio.setOnClickListener(v -> {

            Toast.makeText(this,
                    "Servicio detenido",
                    Toast.LENGTH_SHORT).show();

            Intent intent = new Intent(
                    MainActivity.this,
                    MiServicio.class);

            stopService(intent);
        });
    }
}