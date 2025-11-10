package com.example.storagedemo;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

/*
 * SharedPrefsActivity
 * ----------------------------------------------------
 * Guarda múltiplos utilizadores acumulados (não substitui os anteriores)
 * e permite editar o último registo apenas se for o mesmo utilizador.
 */

public class SharedPrefsActivity extends AppCompatActivity {

    private EditText edtNome, edtNumero;
    private Switch swModoEscuro;
    private TextView txtResultado;
    private SharedPreferences prefs;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_shared_prefs);

        edtNome = findViewById(R.id.edtNome);
        edtNumero = findViewById(R.id.edtNumero);
        swModoEscuro = findViewById(R.id.swModoEscuro);
        txtResultado = findViewById(R.id.txtResultado);
        Button btnGuardar = findViewById(R.id.btnGuardar);
        Button btnMostrar = findViewById(R.id.btnMostrar);

        prefs = getSharedPreferences("MyPrefs", MODE_PRIVATE);



        // GUARDAR (acrescenta ou edita o último registo)
        btnGuardar.setOnClickListener(v -> {
            String nome = edtNome.getText().toString().trim();
            String numero = edtNumero.getText().toString().trim();
            boolean modoEscuro = swModoEscuro.isChecked();

            // Lê a lista existente
            String anteriores = prefs.getString("lista", "");

            // Lê o último registo guardado
            String ultimoNome = prefs.getString("ultimo_nome", null);
            String ultimoNumero = prefs.getString("ultimo_numero", null);
            boolean ultimoModo = prefs.getBoolean("ultimo_modo", false);

            // Novo registo formatado
            String novoRegisto = "Utilizador: " + nome +
                    ", Número: " + numero +
                    ", Modo Escuro: " + modoEscuro + "\n";

            String atualizados = anteriores;

            //  Se o nome for o mesmo do último, edita o último registo
            if (ultimoNome != null && ultimoNome.equalsIgnoreCase(nome)) {
                String registoAntigo = "Utilizador: " + ultimoNome +
                        ", Número: " + ultimoNumero +
                        ", Modo Escuro: " + ultimoModo + "\n";

                if (anteriores.contains(registoAntigo)) {
                    atualizados = anteriores.replace(registoAntigo, novoRegisto);
                } else {
                    atualizados += novoRegisto;
                }

            } else {
                // Nome diferente → adiciona novo utilizador
                atualizados += novoRegisto;
            }

            // Guarda tudo novamente
            SharedPreferences.Editor editor = prefs.edit();
            editor.putString("lista", atualizados);
            editor.putString("ultimo_nome", nome);
            editor.putString("ultimo_numero", numero);
            editor.putBoolean("ultimo_modo", modoEscuro);

            boolean ok = editor.commit();
            if (!ok)
                Log.e("Prefs", "Falha ao guardar preferências!");
            else
                Toast.makeText(this, "Registo guardado/atualizado!", Toast.LENGTH_SHORT).show();
        });

        // MOSTRAR (lista completa)
        btnMostrar.setOnClickListener(v -> {
            String lista = prefs.getString("lista", "(Nenhum registo ainda)");
            txtResultado.setText(lista);
        });
    }


}
