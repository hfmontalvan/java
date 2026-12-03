package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Producto;

public class TestProducto {

    public static void main(String[] args) {

        // Creamos un objeto de tipo Producto.
        Producto producto1 = new Producto("Monitor", 200);

        // Consultamos el precio inicial.
        System.out.println("Producto: "
                + producto1.getNombre());

        System.out.println("Precio inicial: "
                + producto1.getPrecio());

        // Enviamos un precio negativo al setter.
        producto1.setPrecio(-300);

        // Verificamos si el setter corrigio el precio.
        System.out.println("Precio corregido: "
                + producto1.getPrecio());

        // Calculamos un descuento del 20%.
        double precioFinal = producto1.calcularPrecioPromo(20);

        System.out.println("Precio promocional: "
                + precioFinal);

        // Comprobamos que el precio original no cambio.
        System.out.println("Precio original: "
                + producto1.getPrecio());
    }
}