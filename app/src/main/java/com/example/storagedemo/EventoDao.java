package com.example.storagedemo;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;

@Dao
public interface EventoDao {
    @Insert
    void inserirEvento(Evento evento);

    @Query("SELECT * FROM Evento")
    List<Evento> listarEventos();

    @Query("DELETE FROM Evento")
    void apagarTodos();
}
