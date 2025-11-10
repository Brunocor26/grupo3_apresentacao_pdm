package com.example.storagedemo;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.io.*;

public class FileActivity extends AppCompatActivity {
    EditText edtTexto;
    TextView txtConteudo;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_file);

        edtTexto = findViewById(R.id.edtTexto);
        txtConteudo = findViewById(R.id.txtConteudo);
        Button btnGuardar = findViewById(R.id.btnGuardarFicheiro);
        Button btnLer = findViewById(R.id.btnLerFicheiro);

        btnGuardar.setOnClickListener(v -> {
            try (FileOutputStream fos = openFileOutput("nota.txt", MODE_APPEND)) {
                fos.write(edtTexto.getText().toString().getBytes());
                fos.write("\n".getBytes());
                Toast.makeText(this, "Ficheiro guardado!", Toast.LENGTH_SHORT).show();
            } catch (IOException e) {
                e.printStackTrace();
            }
        });

        btnLer.setOnClickListener(v -> {
            try (BufferedReader reader = new BufferedReader(
                    new InputStreamReader(openFileInput("nota.txt")))) {
                StringBuilder sb = new StringBuilder();
                String linha;
                while ((linha = reader.readLine()) != null) sb.append(linha).append("\n");
                txtConteudo.setText(sb.toString());
            } catch (IOException e) {
                e.printStackTrace();
            }
        });
    }
}
