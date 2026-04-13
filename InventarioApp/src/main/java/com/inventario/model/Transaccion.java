package com.inventario.model;

import java.time.LocalDateTime;

public class Transaccion {
    protected int id;
    protected LocalDateTime fecha;
    protected int idSucursal;

    public Transaccion(int id, int idSucursal) {
        this.id = id;
        this.idSucursal = idSucursal;
        this.fecha = LocalDateTime.now();
    }
}
