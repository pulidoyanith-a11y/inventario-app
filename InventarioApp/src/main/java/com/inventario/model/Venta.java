package com.inventario.model;

public class Venta extends Transaccion {
    private int idProducto;
    private int cantidad;
    private double precio;

    public Venta(int id, int idSucursal, int idProducto, int cantidad, double precio) {
        super(id, idSucursal);
        this.idProducto = idProducto;
        this.cantidad = cantidad;
        this.precio = precio;
    }
}
