package com.example.atividadejonathan;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    //Variaveis para não perder a cor e a cidade
    private static final String STATE_COR = "state_cor";
    private static final String STATE_CIDADE = "state_cidade";

    //Variaveis da tela
    private TextView txtCor;
    private TextView txtCidade;
    private EditText editNomeUser;

    //Variaveis para segurar a cor antes de salvar
    private String corSelecionada;
    private String cidadeSelecionada;

    //dao
    private UsuarioDAO usuarioDAO;
    //adapter
    private UsuarioAdapter usuarioAdapter;

    //Recebe a resposta da cor usando o launcher
    private final ActivityResultLauncher<Intent> launcherCor = registerForActivityResult(
            new ActivityResultContracts.StartActivityForResult(),
            result -> {
                if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                    String corEscolhida = result.getData().getStringExtra("CorSalva");
                    if (corEscolhida != null && !corEscolhida.trim().isEmpty()) {
                        corSelecionada = corEscolhida.trim();
                        txtCor.setText("Cor : " + corSelecionada);
                        return;
                    }
                }
                //Caso o usuário volte sem escolher nada
                corSelecionada = null;
                txtCor.setText("Cor : nenhuma cor escolhida");
                Toast.makeText(MainActivity.this, "nenhuma cor escolhida", Toast.LENGTH_SHORT).show();
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //Conecta as variáveis as ids
        txtCor = findViewById(R.id.corSv);
        txtCidade = findViewById(R.id.cidadeSv);
        editNomeUser = findViewById(R.id.nomeUser);
        Button btnsuaCor = findViewById(R.id.suaCor);
        Button btnsuaCidade = findViewById(R.id.suaCidade);
        Button btnSalvar = findViewById(R.id.salvarRegistro);
        ListView listaUsuarios = findViewById(R.id.listaUsuarios);

        //Inicializa o DAO e conecta ao adapter
        usuarioDAO = new UsuarioDAO(this);
        usuarioAdapter = new UsuarioAdapter(this);
        listaUsuarios.setAdapter(usuarioAdapter);

        //Não perder as informações da tela caso vire o celular
        if (savedInstanceState != null) {
            corSelecionada = savedInstanceState.getString(STATE_COR);
            cidadeSelecionada = savedInstanceState.getString(STATE_CIDADE);
            atualizarTextosSelecao();
        }

        //abre a tela para escolher a cidade
        btnsuaCidade.setOnClickListener(v -> {
            String nomeUsuario = editNomeUser.getText().toString();
            Intent intent = new Intent(MainActivity.this, MainActivity2.class);
            intent.putExtra("NomeSalvo", nomeUsuario);
            startActivity(intent);
        });

        //abre a tela para escolher a cor
        btnsuaCor.setOnClickListener(v -> {
            String nomeUsuario = editNomeUser.getText().toString();
            Intent intent = new Intent(MainActivity.this, MainActivity3.class);
            intent.putExtra("NomeSalvo", nomeUsuario);
            launcherCor.launch(intent);
        });

        //salva as informações no banco de dados
        btnSalvar.setOnClickListener(v -> salvarUsuario());

        //carrega os dados salvos
        atualizarCidade(getIntent());
        carregarUsuarios();
    }

    //Salva as escolhas atuais na memória temporária antes da tela girar
    @Override
    protected void onSaveInstanceState(@NonNull Bundle outState) {
        super.onSaveInstanceState(outState);
        outState.putString(STATE_COR, corSelecionada);
        outState.putString(STATE_CIDADE, cidadeSelecionada);
    }

    //salva a cidade quando volta da escolha da cidade
    @Override
    protected void onNewIntent(@NonNull Intent intent) {
        super.onNewIntent(intent);
        setIntent(intent);
        atualizarCidade(intent);
    }

    private void atualizarCidade(Intent intent) {
        if (intent != null) {
            String cidadeEscolhida = intent.getStringExtra("CidadeSalva");
            if (cidadeEscolhida != null && !cidadeEscolhida.trim().isEmpty()) {
                cidadeSelecionada = cidadeEscolhida.trim();
                txtCidade.setText("Cidade : " + cidadeSelecionada);
                intent.removeExtra("CidadeSalva"); // Limpa para não repetir ao girar a tela
            }
        }
    }

    private void atualizarTextosSelecao() {
        if (corSelecionada != null && !corSelecionada.trim().isEmpty()) {
            txtCor.setText("Cor : " + corSelecionada);
        }
        if (cidadeSelecionada != null && !cidadeSelecionada.trim().isEmpty()) {
            txtCidade.setText("Cidade : " + cidadeSelecionada);
        }
    }

    //Inicio do SQLight
    private void salvarUsuario() {
        String nome = editNomeUser.getText().toString();
        Usuario usuario = new Usuario(nome, corSelecionada, cidadeSelecionada);
        try {
            UsuarioValidador.validar(usuario);
            long id = usuarioDAO.adicionar(usuario);

            if (id != -1) {
                Toast.makeText(this, "Usuário salvo com sucesso!", Toast.LENGTH_SHORT).show();
                limparFormulario();
                carregarUsuarios();
            } else {
                Toast.makeText(this, "Erro ao salvar usuário no banco.", Toast.LENGTH_SHORT).show();
            }
        } catch (ValidacaoException e) {
            Toast.makeText(this, e.getMessage(), Toast.LENGTH_SHORT).show();
        }
    }

    private void limparFormulario() {
        editNomeUser.setText("");
        corSelecionada = null;
        cidadeSelecionada = null;
        txtCor.setText("Cor : Pendente");
        txtCidade.setText("Cidade : Pendente");
    }

    private void carregarUsuarios() {
        List<Usuario> usuarios = usuarioDAO.listar();
        usuarioAdapter.atualizarLista(usuarios);
    }
}