package com.david.moviles_juego;

import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Desarrollador extends AppCompatActivity {

    TextView labelTelefono, labelNombre;
    Button btn1;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_desarrollador);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        labelNombre = findViewById(R.id.Vista2_tvNombre);
        labelTelefono = findViewById(R.id.Vista2_tvTelefono);
        btn1 = findViewById(R.id.Vista2_btnRetornar);
        Bundle datos = this.getIntent().getExtras();
        labelNombre.setText("Nombre: " + datos.getString("NOMBRE"));
        labelTelefono.setText("Telefono: " + datos.getString("TELEFONO"));
        btn1.setOnClickListener(v -> finish());

    }
}