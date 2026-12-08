package paquete.Aliens.test;

import paquete.Aliens.Alien;

public class TestPrecioTotal {

    public static void main(String[] args) {

        // Creamos un Alien de 20 cm
        Alien alien1 = new Alien(20, "Verde");

        // Precio inicial
        System.out.println("Precio inicial: $"
                + alien1.getPrecioTotal());

        // Agregamos 2 brazos
        alien1.agregarBrazos(2);
        System.out.println("Precio con brazos: $"
                + alien1.getPrecioTotal());

        // Agregamos 2 piernas
        alien1.agregarPiernas(2);
        System.out.println("Precio con piernas: $"
                + alien1.getPrecioTotal());

        // Agregamos 3 ojos
        alien1.agregarOjos(3);
        System.out.println("Precio con ojos: $"
                + alien1.getPrecioTotal());

        // Mostramos todos los atributos del objeto
        alien1.imprimir();
    }
}