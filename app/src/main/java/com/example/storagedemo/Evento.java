package com.example.storagedemo;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity
public class Evento {
    @PrimaryKey(autoGenerate = true)
    public int id;

    public String titulo;
    public String descricao;
    public String data;

    public Evento(String titulo, String descricao, String data) {
        this.titulo = titulo;
        this.descricao = descricao;
        this.data = data;
    }
}
