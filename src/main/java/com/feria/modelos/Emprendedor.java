package com.feria.modelos;

import com.feria.utils.Categoria;
import com.feria.utils.Email;
import com.feria.utils.Money;
import com.feria.utils.Telefono;
import java.util.ArrayList;
import java.util.List;


public class Emprendedor {
    private String nombre;
    private String id;
    private Telefono telefono;
    private Email email;
    private Categoria categoria;


    private List<Producto> productos;

    public Emprendedor(String nom,
                       String id,
                       Telefono tel,
                       Email mail,
                       Categoria categoria) {
        if (nom == null || nom.trim().length() <= 2) {
            throw new IllegalArgumentException("El nombre debe tener más de 2 caracteres");
        }
        this.nombre = nom;
        this.id = id;
        this.telefono = tel;
        this.email = mail;
        this.categoria = categoria;
        this.productos = new ArrayList<>();
    }

    public String getNombre() {
        return nombre;
    }

    public String getId(){return id;}

    public Categoria getCategoria(){return categoria;}

    public void crearProducto(String nombre, Money precio,int stock){
        Producto producto = new Producto(nombre,precio,stock);
        productos.add(producto);
    }

    public Money calcularValorTotalStock() {
        Money total = new Money();
        for (Producto p : productos) {
            total = total.sumar(p.valorTotal());
        }
        return total;
    }
    public Producto encontrarProducto (String productNombre){
        return this.productos.stream()
                .filter(p -> p.getNombre().equalsIgnoreCase(productNombre))
                .findFirst()
                .orElseThrow((()->
                        new RuntimeException("Producto no encontrado "+ productNombre)));
    }

    public Producto venderProducto(String producNombre, int cantidad){
        Producto producto = encontrarProducto(producNombre);
        producto.validarStock(cantidad);
        producto.reducirStock(cantidad);
        return producto;
    }

    public boolean tieneStockBajo() {
        return productos.stream()
                .anyMatch(Producto::hayStockBajo);
    }

    public int sizeProductos(){
        return productos.size();
    }

    public String mostrarInfo() {
        StringBuilder info = new StringBuilder();
        info.append("Emprendedor: ").append(nombre).append("\n");
        info.append("ID: ").append(id).append("\n");
        info.append("Contacto: ")
                .append(telefono.numbers())
                .append(" | ")
                .append(email.email())
                .append("\n");
        info.append("Categoría: ").append(categoria.getTexto()).append("\n");

        for (Producto p : productos) {
            info.append(p.detalle()).append("\n");
        }

        return info.toString();
    }
    public void eliminarProducto(String nombre){
        Producto productoEncontrado = encontrarProducto(nombre);
        productos.remove(productoEncontrado);
    }
}
