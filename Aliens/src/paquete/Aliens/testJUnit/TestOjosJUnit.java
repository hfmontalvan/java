package paquete.Aliens.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import paquete.Aliens.Alien;

public class TestOjosJUnit {

    @Test
    public void testOjosAlienPequenio() {

        Alien alien = new Alien(10, "Verde");

        // Un Alien de 10 cm permite máximo 3 ojos
        assertTrue(alien.agregarOjos(3));

        // Verificamos el atributo
        assertEquals(3, alien.getNumeroOjos());
    }

    @Test
    public void testOjosAlienMediano() {

        Alien alien = new Alien(20, "Azul");

        // Un Alien de 20 cm permite máximo 5 ojos
        assertTrue(alien.agregarOjos(5));

        assertEquals(5, alien.getNumeroOjos());
    }

    @Test
    public void testOjosAlienGrande() {

        Alien alien = new Alien(30, "Morado");

        // Un Alien de 30 cm permite máximo 7 ojos
        assertTrue(alien.agregarOjos(7));

        assertEquals(7, alien.getNumeroOjos());
    }

    @Test
    public void testSuperarLimiteOjos() {

        Alien alien = new Alien(10, "Verde");

        // Intentamos agregar 4 ojos cuando solo permite 3
        assertFalse(alien.agregarOjos(4));

        // No se debe agregar ningún ojo
        assertEquals(0, alien.getNumeroOjos());
    }

    @Test
    public void testOjosAcumulados() {

        Alien alien = new Alien(15, "Azul");

        // Agregamos ojos en diferentes momentos
        assertTrue(alien.agregarOjos(3));
        assertTrue(alien.agregarOjos(2));

        // El Alien ya tiene el máximo permitido
        assertFalse(alien.agregarOjos(1));

        // La cantidad debe permanecer en 5
        assertEquals(5, alien.getNumeroOjos());
    }

    @Test
    public void testCambioDeRango() {

        // Comprobamos el inicio del segundo rango
        Alien alien1 = new Alien(11, "Verde");

        assertTrue(alien1.agregarOjos(5));
        assertFalse(alien1.agregarOjos(1));

        // Comprobamos el inicio del tercer rango
        Alien alien2 = new Alien(21, "Azul");

        assertTrue(alien2.agregarOjos(7));
        assertFalse(alien2.agregarOjos(1));
    }

    @Test
    public void testCantidadInvalida() {

        Alien alien = new Alien(20, "Verde");

        // No permitimos cantidades negativas ni cero
        assertFalse(alien.agregarOjos(-2));
        assertFalse(alien.agregarOjos(0));

        assertEquals(0, alien.getNumeroOjos());
    }
}