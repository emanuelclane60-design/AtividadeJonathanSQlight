package com.example.atividadejonathan;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity2 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main2);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //Ids de tudo
        TextView txtSaudacoes = findViewById(R.id.saudacoes1);
        EditText editNomeCidade = findViewById(R.id.nomeCidade);
        Button btnSalvarCidade = findViewById(R.id.salvarCidade);

        //nome do usuario
        String nomeRecebido = getIntent().getStringExtra("NomeSalvo");
        if (nomeRecebido != null && !nomeRecebido.isEmpty()) {
            txtSaudacoes.setText("Olá, " + nomeRecebido);
        } else {
            txtSaudacoes.setText("Olá, visitante");
        }

        //salvar a cidade(sem launcher)
        btnSalvarCidade.setOnClickListener(v -> {
            String cidadeDigitada = editNomeCidade.getText().toString();

            Intent intentVoltar = new Intent(MainActivity2.this, MainActivity.class);
            intentVoltar.putExtra("CidadeSalva", cidadeDigitada);
            intentVoltar.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(intentVoltar);
            finish();
        });
    }
}