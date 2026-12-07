package paquete.Aliens.testJUnit;

// Importamos las aserciones de JUnit 5
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;

// Importamos nuestra clase de negocio
import paquete.Aliens.Alien;

public class TestPrecioTotalJUnit {

    @Test
    public void testPrecioInicial() {

        // Creamos un Alien sin ojos ni extremidades
        Alien alien = new Alien(20, "Verde");

        // El precio total debe iniciar en cero
        assertEquals(0, alien.getPrecioTotal(), 0.0001);
    }

    @Test
    public void testPrecioConBrazos() {

        Alien alien = new Alien(20, "Verde");

        // Agregamos 2 brazos
        assertTrue(alien.agregarBrazos(2));

        // Precio cuerpo: 4
        // Precio brazos: 2 * 2 = 4
        // Precio total: 4 + 4 = 8
        assertEquals(8, alien.getPrecioTotal(), 0.0001);
    }

    @Test
    public void testPrecioConPiernas() {

        Alien alien = new Alien(20, "Azul");

        // Agregamos 2 piernas
        assertTrue(alien.agregarPiernas(2));

        // Precio cuerpo: 4
        // Precio piernas: 2 * 2 = 4
        // Precio total: 8
        assertEquals(8, alien.getPrecioTotal(), 0.0001);
    }

    @Test
    public void testPrecioConOjos() {

        Alien alien = new Alien(20, "Morado");

        // Agregamos 3 ojos
        assertTrue(alien.agregarOjos(3));

        // Precio cuerpo: 4
        // Precio ojos: 3 * 1 = 3
        // Precio total: 7
        assertEquals(7, alien.getPrecioTotal(), 0.0001);
    }

    @Test
    public void testPrecioTotalCombinado() {

        Alien alien = new Alien(20, "Verde");

        // Agregamos 2 brazos
        assertTrue(alien.agregarBrazos(2));
        assertEquals(8, alien.getPrecioTotal(), 0.0001);

        // Agregamos 2 piernas
        assertTrue(alien.agregarPiernas(2));
        assertEquals(12, alien.getPrecioTotal(), 0.0001);

        // Agregamos 3 ojos
        assertTrue(alien.agregarOjos(3));
        assertEquals(15, alien.getPrecioTotal(), 0.0001);
    }

    @Test
    public void testPrecioConExtremidadesRechazadas() {

        Alien alien = new Alien(20, "Azul");

        // Agregamos el máximo de extremidades
        assertTrue(alien.agregarBrazos(6));
        assertTrue(alien.agregarPiernas(4));

        // Precio cuerpo: 4
        // Precio extremidades: 10 * 2 = 20
        // Precio total: 24
        assertEquals(24, alien.getPrecioTotal(), 0.0001);

        // Intentamos superar el límite permitido
        assertFalse(alien.agregarPiernas(1));

        // Verificamos que los atributos no cambiaron
        assertEquals(6, alien.getNumeroBrazos());
        assertEquals(4, alien.getNumeroPies());

        // El precio tampoco debe cambiar
        assertEquals(24, alien.getPrecioTotal(), 0.0001);
    }

    @Test
    public void testPrecioConOjosRechazados() {

        Alien alien = new Alien(20, "Verde");

        // Un Alien de 20 cm permite máximo 5 ojos
        assertTrue(alien.agregarOjos(5));

        // Precio cuerpo: 4
        // Precio ojos: 5 * 1 = 5
        // Precio total: 9
        assertEquals(9, alien.getPrecioTotal(), 0.0001);

        // Intentamos agregar un ojo adicional
        assertFalse(alien.agregarOjos(1));

        // El número de ojos no debe cambiar
        assertEquals(5, alien.getNumeroOjos());

        // El precio debe mantenerse en 9
        assertEquals(9, alien.getPrecioTotal(), 0.0001);
    }
}