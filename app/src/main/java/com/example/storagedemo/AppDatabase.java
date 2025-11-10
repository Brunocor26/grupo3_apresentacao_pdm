package com.example.storagedemo;

import androidx.room.Database;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import android.content.Context;

@Database(entities = {Evento.class}, version = 1)
public abstract class AppDatabase extends RoomDatabase {
    public abstract EventoDao eventoDao();

    private static AppDatabase INSTANCE;

    public static synchronized AppDatabase getDatabase(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(
                    context.getApplicationContext(),
                    AppDatabase.class,
                    "eventos_room.db"
            ).allowMainThreadQueries().build();
        }
        return INSTANCE;
    }
}
