package com.david.moviles_juego;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText txtNombre, txtTelefono;
    TextView labelNombre, labelTelefono;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        txtNombre = findViewById(R.id.Vista1_inputNombre);
        txtTelefono = findViewById(R.id.Vista1_inputTelefono);
        labelNombre = findViewById(R.id.Vista1_tvNombre);
        labelTelefono = findViewById(R.id.Vista1_tvTelefono);
    }

    public int validar() {
        int b = 0;
        if (!txtNombre.getText().toString().isEmpty() && !txtTelefono.getText().toString().isEmpty()) {
            b = 1;
        } else if (txtNombre.getText().toString().isEmpty()) {
            Toast.makeText(this, "Falta el nombre", Toast.LENGTH_SHORT).show();
            txtNombre.requestFocus();
        } else {
            Toast.makeText(this, "Falta el telefono", Toast.LENGTH_SHORT).show();
            txtTelefono.requestFocus();
        }
        return b;
    }

    public void borrar() {
        txtNombre.setText("");
        txtTelefono.setText("");
        txtNombre.requestFocus();
    }

    public void onClick(View view) {
        Intent abrir = null;


        if (view.getId() == R.id.Vista1_btnCargar) {
            if (validar() == 1) {
                labelNombre.setText("Nombre: " + txtNombre.getText().toString());
                labelTelefono.setText("Telefono: " + txtTelefono.getText().toString());
                borrar();
            }
        }

        if(view.getId()==R.id.Vista1_btnEnviar){
            if(validar()==1){
                abrir = new Intent(this, Desarrollador.class);
                Bundle datos = new Bundle();
                datos.putString("NOMBRE", txtNombre.getText().toString());
                datos.putString("TELEFONO", txtTelefono.getText().toString());
                abrir.putExtras(datos);
                startActivity(abrir);
                borrar();
            }

        }

        if(view.getId()==R.id.Vista1_btnAdivinar){
            abrir = new Intent(this, Adivina.class);
            startActivity(abrir);
        }

    }
}