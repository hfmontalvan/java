package paquete.Aliens.testJUnit;

// Importamos las aserciones de JUnit 5
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;

import org.junit.jupiter.api.Test;
import paquete.Aliens.Alien;

public class TestExtremidadesJUnit {

    @Test
    public void testAgregarBrazos() {

        // Creamos un Alien
        Alien alien = new Alien(20, "Verde");

        // Intentamos agregar 4 brazos
        boolean resultado = alien.agregarBrazos(4);

        // Verificamos que la operación fue aceptada
        assertTrue(resultado);

        // Verificamos que el atributo fue actualizado
        assertEquals(4, alien.getNumeroBrazos());
    }

    @Test
    public void testAgregarPiernas() {

        Alien alien = new Alien(20, "Azul");

        // Agregamos 3 piernas
        boolean resultado = alien.agregarPiernas(3);

        assertTrue(resultado);
        assertEquals(3, alien.getNumeroPies());
    }

    @Test
    public void testLimiteExtremidades() {

        Alien alien = new Alien(20, "Morado");

        // Agregamos exactamente 10 brazos
        boolean resultado = alien.agregarBrazos(10);

        // El límite de 10 está permitido
        assertTrue(resultado);
        assertEquals(10, alien.getNumeroBrazos());
    }

    @Test
    public void testSuperarLimiteBrazos() {

        Alien alien = new Alien(20, "Verde");

        // Intentamos superar el máximo permitido
        boolean resultado = alien.agregarBrazos(11);

        // La operación debe ser rechazada
        assertFalse(resultado);

        // El atributo debe permanecer sin cambios
        assertEquals(0, alien.getNumeroBrazos());
    }

    @Test
    public void testExtremidadesCombinadas() {

        Alien alien = new Alien(20, "Azul");

        // Agregamos 6 brazos
        assertTrue(alien.agregarBrazos(6));

        // Agregamos 4 piernas
        assertTrue(alien.agregarPiernas(4));

        // Ya tenemos 10 extremidades
        // Intentamos agregar una pierna adicional
        assertFalse(alien.agregarPiernas(1));

        // Verificamos que los atributos no cambiaron
        assertEquals(6, alien.getNumeroBrazos());
        assertEquals(4, alien.getNumeroPies());
    }
}