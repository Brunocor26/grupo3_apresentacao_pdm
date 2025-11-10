package com.example.storagedemo;

import android.content.*;
import android.database.Cursor;
import android.database.sqlite.*;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DB_NAME = "tarefas.db";
    private static final int DB_VERSION = 1;

    public DatabaseHelper(Context ctx) {
        super(ctx, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE tarefas (id INTEGER PRIMARY KEY AUTOINCREMENT, nome TEXT)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldV, int newV) {
        db.execSQL("DROP TABLE IF EXISTS tarefas");
        onCreate(db);
    }

    public void adicionarTarefa(String nome) {
        SQLiteDatabase db = getWritableDatabase();
        ContentValues cv = new ContentValues();
        cv.put("nome", nome);
        db.insert("tarefas", null, cv);
    }

    public Cursor getTarefas() {
        SQLiteDatabase db = getReadableDatabase();
        return db.rawQuery("SELECT * FROM tarefas", null);
    }
}
