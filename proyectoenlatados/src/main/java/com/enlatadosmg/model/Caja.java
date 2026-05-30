package com.enlatadosmg.model;

import java.time.LocalDateTime;

public class Caja {

    private int id;
    private LocalDateTime fechaIngreso;

    public Caja() {
    }

    public Caja(int id, LocalDateTime fechaIngreso) {
        this.id = id;
        this.fechaIngreso = fechaIngreso;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public LocalDateTime getFechaIngreso() {
        return fechaIngreso;
    }

    public void setFechaIngreso(LocalDateTime fechaIngreso) {
        this.fechaIngreso = fechaIngreso;
    }
}