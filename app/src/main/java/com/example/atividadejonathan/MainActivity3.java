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

public class MainActivity3 extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main3);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        //Ids
        TextView txtSaudacoes = findViewById(R.id.saudacoes);
        EditText editCorNome = findViewById(R.id.corNome);
        Button btnSalvarCor = findViewById(R.id.salvarCor);
        Button btnVoltar = findViewById(R.id.voltar);

        //Nome do usuario
        String nomeRecebido = getIntent().getStringExtra("NomeSalvo");
        if (nomeRecebido != null && !nomeRecebido.isEmpty()) {
            txtSaudacoes.setText("Olá, " + nomeRecebido);
        } else {
            txtSaudacoes.setText("Olá, visitante");
        }

        //salvar cor(com launcher)
        btnSalvarCor.setOnClickListener(v -> {
            String corDigitada = editCorNome.getText().toString();

            Intent intentVoltar = new Intent();
            intentVoltar.putExtra("CorSalva", corDigitada);
            setResult(RESULT_OK, intentVoltar);
            finish();
        });

        //caso volte sem escolher a cor
        btnVoltar.setOnClickListener(v -> {
            setResult(RESULT_CANCELED);
            finish();
        });
    }
}
