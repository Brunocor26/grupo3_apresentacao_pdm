package com.example.storagedemo;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

public class DatabaseActivity extends AppCompatActivity {
    EditText edtTarefa;
    TextView txtLista;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_database);

        edtTarefa = findViewById(R.id.edtTarefa);
        txtLista = findViewById(R.id.txtLista);
        Button btnAdd = findViewById(R.id.btnAdd);
        Button btnMostrar = findViewById(R.id.btnMostrar);
        db = new DatabaseHelper(this);

        btnAdd.setOnClickListener(v -> {
            db.adicionarTarefa(edtTarefa.getText().toString());
            Toast.makeText(this, "Tarefa adicionada!", Toast.LENGTH_SHORT).show();
        });

        btnMostrar.setOnClickListener(v -> {
            Cursor c = db.getTarefas();
            StringBuilder sb = new StringBuilder();
            while (c.moveToNext()) {
                sb.append(c.getInt(0)).append(". ").append(c.getString(1)).append("\n");
            }
            txtLista.setText(sb.toString());
        });
    }
}
