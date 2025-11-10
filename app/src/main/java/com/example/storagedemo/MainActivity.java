package com.example.storagedemo;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        Button btnPrefs = findViewById(R.id.btnPrefs);
        Button btnFile = findViewById(R.id.btnFile);
        Button btnDb = findViewById(R.id.btnDb);
        Button btnRoom = findViewById(R.id.btnRoom);


        btnPrefs.setOnClickListener(v -> startActivity(new Intent(this, SharedPrefsActivity.class)));
        btnFile.setOnClickListener(v -> startActivity(new Intent(this, FileActivity.class)));
        btnDb.setOnClickListener(v -> startActivity(new Intent(this, DatabaseActivity.class)));
        btnRoom.setOnClickListener(v -> startActivity(new Intent(this, RoomActivity.class))); // <-- abre Room

    }
}
