package com.example.biggernumber;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText etInsert;
    private TextView etIndex;
    private TextView etNumberBigger;
    private TextView etNumberMinor;

    Integer[] numberVet = new Integer[20];
    Integer i = 20;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.etNumber), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        etInsert = findViewById(R.id.etInsert);
        etIndex = findViewById(R.id.etIndex);
        etNumberBigger = findViewById(R.id.etNumberBigger);
        etNumberMinor = findViewById(R.id.etNumberMinor);
        Button etButton = findViewById(R.id.etButton);

        etButton.setOnClickListener(op -> calc());

    }

    private void calc (){

        if (etInsert.getText().toString().isEmpty()) {
            return;
        }

        if(i > 0){
            int z = i - 1;
            numberVet[z] = Integer.parseInt(etInsert.getText().toString());
            etIndex.setText(String.valueOf(z));
            etInsert.setText("");
            i--;
        }

        Integer menorNumero = 0;
        Integer maiorNumero = 0;

        if(i == 0) {

            for (int j = 0; j < 20; j++) {
                if (j == 0) {
                    menorNumero = numberVet[j];
                    maiorNumero = numberVet[j];
                }

                if (numberVet[j] < menorNumero) {
                    menorNumero = numberVet[j];
                } else if (numberVet[j] > maiorNumero) {
                    maiorNumero = numberVet[j];
                }

            }

            etNumberBigger.setText(String.valueOf(maiorNumero));
            etNumberMinor.setText(String.valueOf(menorNumero));
        }
    }
}