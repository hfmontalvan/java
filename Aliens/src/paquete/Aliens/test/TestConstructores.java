package paquete.Aliens.test;

// Importamos nuestra clase de negocio
import paquete.Aliens.Alien;

public class TestConstructores {

    public static void main(String[] args) {

        // Objeto 1: tamaño válido
        Alien alien1 = new Alien(20, "Verde");
        alien1.imprimir();

        // Objeto 2: tamaño inferior al mínimo
        Alien alien2 = new Alien(2, "Azul");
        alien2.imprimir();

        // Objeto 3: tamaño superior al máximo
        Alien alien3 = new Alien(40, "Morado");
        alien3.imprimir();
    }
}