package com.feria.modelos;


import com.feria.utils.Money;


public class Producto {


    private String nombre;
    private Money precio;
    private int stock;
    private int umbralStock;


    public Producto(String nombre, Money precio, int stock,int umbralStock) {
        if (stock < 0){ throw new IllegalArgumentException("Stock Menor a 0");}
        if (umbralStock<0){throw new IllegalArgumentException("Umbral menor a 0");}
        this.nombre = nombre;
        this.precio = precio;
        this.stock = stock;
        this.umbralStock=umbralStock;
    }

    public Producto(String nombre, Money precio, int stock){
        this(nombre,precio,stock,5);
    }

    public Money valorTotal() {
        return precio.multiplicar(stock);
    }


    public String detalle() {
        return nombre + " - " + precio.toString() + " (stock: " + stock + ")";
    }


    public boolean hayStockBajo() {
        return stock < umbralStock;
    }

    public void reducirStock(int cantidad){
        if (cantidad <= 0) throw new IllegalArgumentException("Cantidad menor a 0");
        if (stock < cantidad) throw new IllegalStateException("Falta de stock");
        stock -= cantidad;
    }

    public void validarStock(int cantidad) {
        if (!(this.stock>=cantidad)) {
            throw new IllegalStateException("Stock insuficiente para el producto: " + nombre);
        }
    }

    public String getNombre(){return nombre;}

    public int getStock(){return stock;}
}

