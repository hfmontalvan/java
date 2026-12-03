package com.cmc.repaso.entidades;

public class Producto {

    // Atributos privados.
    private String nombre;
    private double precio;

    // Constructor.
    public Producto(String nombre, double precio) {

        this.nombre = nombre;

        // Reutilizamos el setter para validar el precio.
        setPrecio(precio);
    }

    // Setter que modifica y valida el precio.
    public void setPrecio(double precio) {

        // Comprobamos si el precio es negativo.
        if (precio < 0) {

            // Convertimos el valor negativo en positivo.
            this.precio = precio * -1;

        } else {

            // Almacenamos directamente el precio.
            this.precio = precio;
        }
    }

    // Metodo que calcula y retorna el precio promocional.
    public double calcularPrecioPromo(double porcentaje) {

        // Calculamos el valor del descuento.
        double descuento = precio * porcentaje / 100;

        // Calculamos el precio final.
        double precioPromo = precio - descuento;

        // Retornamos el resultado.
        return precioPromo;
    }

    // Getter del nombre.
    public String getNombre() {
        return nombre;
    }

    // Getter del precio.
    public double getPrecio() {
        return precio;
    }
}