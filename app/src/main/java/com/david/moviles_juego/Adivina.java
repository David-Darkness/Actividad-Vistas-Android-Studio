package com.david.moviles_juego;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class Adivina extends AppCompatActivity implements View.OnClickListener {

    EditText txtNumero;
    Button btn1, btn2;
    TextView labelIntentos;
    int L, ng;

    @SuppressLint("WrongViewCast")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_adivina);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        txtNumero = findViewById(R.id.Vista3_inputNumero);
        labelIntentos = findViewById(R.id.Vista3_tvIntentos);
        btn1 = findViewById(R.id.Vista3_btnAnalizar);
        btn2 = findViewById(R.id.Vista3_btnRetornar);
        btn1.setOnClickListener(this);
        btn2.setOnClickListener(this);
        btn2.setEnabled(false);
        L = 1;
        ng = (int) (Math.random() * 10 + 1);
        labelIntentos.setText("Intento: " + L);
        txtNumero.requestFocus();
    }

    @Override
    public void onClick(View view) {
        if (view.getId() == R.id.Vista3_btnRetornar)
            finish();
        if (view.getId() == R.id.Vista3_btnAnalizar) {
            if (txtNumero.getText().toString().isEmpty()) {
                Toast.makeText(this, "Falta un número", Toast.LENGTH_SHORT).show();
                txtNumero.requestFocus();
            } else {
                if (Integer.parseInt(txtNumero.getText().toString()) == ng) {
                    Toast.makeText(this, "Ganó", Toast.LENGTH_SHORT).show();
                    txtNumero.setEnabled(false);
                    btn1.setEnabled(false);
                    btn2.setEnabled(true);
                } else {
                    Toast.makeText(this, "No es el número", Toast.LENGTH_SHORT).show();
                    L++;
                    if (L <= 5) {
                        labelIntentos.setText("Intento: " + L);
                        txtNumero.setText("");
                        txtNumero.requestFocus();
                    } else {
                        Toast.makeText(this, "Perdió, el número era: " + ng, Toast.LENGTH_SHORT).show();
                        txtNumero.setEnabled(false);
                        btn1.setEnabled(false);
                        btn2.setEnabled(true);
                    }
                }
            }
        }
    }
}