package com.example.storagedemo;

import android.os.Bundle;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class RoomActivity extends AppCompatActivity {

    private EditText edtTitulo, edtDescricao, edtData;
    private TextView txtEventos;
    private EventoDao eventoDao;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_room);

        edtTitulo = findViewById(R.id.edtTitulo);
        edtDescricao = findViewById(R.id.edtDescricao);
        edtData = findViewById(R.id.edtData);
        txtEventos = findViewById(R.id.txtEventos);
        Button btnGuardar = findViewById(R.id.btnGuardar);
        Button btnMostrar = findViewById(R.id.btnMostrar);
        Button btnApagar = findViewById(R.id.btnApagar);

        // Inicializa Room
        eventoDao = AppDatabase.getDatabase(this).eventoDao();

        btnGuardar.setOnClickListener(v -> {
            String titulo = edtTitulo.getText().toString();
            String descricao = edtDescricao.getText().toString();
            String data = edtData.getText().toString();

            if (titulo.isEmpty()) {
                Toast.makeText(this, "Preenche o título!", Toast.LENGTH_SHORT).show();
                return;
            }

            eventoDao.inserirEvento(new Evento(titulo, descricao, data));
            Toast.makeText(this, "Evento guardado!", Toast.LENGTH_SHORT).show();
        });

        btnMostrar.setOnClickListener(v -> {
            List<Evento> eventos = eventoDao.listarEventos();
            StringBuilder sb = new StringBuilder();
            for (Evento e : eventos) {
                sb.append("ID: ").append(e.id)
                        .append(" | ").append(e.titulo)
                        .append("\n").append(e.descricao)
                        .append("\nData: ").append(e.data)
                        .append("\n-----------------\n");
            }
            txtEventos.setText(sb.toString());
        });

        btnApagar.setOnClickListener(v -> {
            eventoDao.apagarTodos();
            txtEventos.setText("");
            Toast.makeText(this, "Todos os eventos apagados!", Toast.LENGTH_SHORT).show();
        });
    }
}
