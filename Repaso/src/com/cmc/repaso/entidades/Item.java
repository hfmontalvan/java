package com.cmc.repaso.entidades;

public class Item {

    // Atributos privados.
    private String nombre;
    private int productosActuales;
    private int productosDevueltos;
    private int productosVendidos;

    // Setter para asignar el nombre.
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Setter para asignar el inventario inicial.
    public void setProductosActuales(int productosActuales) {

        this.productosActuales = productosActuales;
    }

    // Metodo que imprime el estado del objeto.
    public void imprimir() {

        System.out.println("Producto: " + nombre);

        System.out.println("Productos actuales: "
                + productosActuales);

        System.out.println("Productos vendidos: "
                + productosVendidos);

        System.out.println("Productos devueltos: "
                + productosDevueltos);

        System.out.println("---------------------");
    }

    // Metodo para realizar una venta.
    public void vender(int cantidad) {

        // Disminuimos los productos disponibles.
        productosActuales = productosActuales - cantidad;

        // Incrementamos los productos vendidos.
        productosVendidos = productosVendidos + cantidad;
    }

    // Metodo para realizar una devolucion.
    public void devolver(int cantidad) {

        // Los productos regresan al inventario.
        productosActuales = productosActuales + cantidad;

        // Disminuimos las ventas.
        productosVendidos = productosVendidos - cantidad;

        // Incrementamos las devoluciones.
        productosDevueltos = productosDevueltos + cantidad;
    }
}