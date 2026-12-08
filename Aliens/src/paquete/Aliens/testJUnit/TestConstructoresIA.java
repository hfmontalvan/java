package paquete.Aliens.testJUnit;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import paquete.Aliens.Alien;

public class TestConstructoresIA {

    @Test
    public void testLimiteInferiorExacto() {

        // Probamos exactamente el tamaño mínimo permitido
        Alien alien = new Alien(5, "Verde");

        assertEquals(5, alien.getTamanio());

        // Verificamos los precios correspondientes
        assertEquals(1, alien.getPrecioCuerpo(), 0.0001);
        assertEquals(0.5, alien.getPrecioExtremidad(), 0.0001);
        assertEquals(0.25, alien.getPrecioOjo(), 0.0001);
    }

    @Test
    public void testLimiteSuperiorExacto() {

        // Probamos exactamente el tamaño máximo permitido
        Alien alien = new Alien(30, "Azul");

        assertEquals(30, alien.getTamanio());

        assertEquals(6, alien.getPrecioCuerpo(), 0.0001);
        assertEquals(3, alien.getPrecioExtremidad(), 0.0001);
        assertEquals(1.5, alien.getPrecioOjo(), 0.0001);
    }

    @Test
    public void testPreciosConTamanioInferior() {

        // Enviamos un tamaño fuera del rango permitido
        Alien alien = new Alien(2, "Morado");

        // El tamaño debe ajustarse a 5
        assertEquals(5, alien.getTamanio());

        // Los precios deben calcularse sobre 5 y no sobre 2
        assertEquals(1, alien.getPrecioCuerpo(), 0.0001);
        assertEquals(0.5, alien.getPrecioExtremidad(), 0.0001);
        assertEquals(0.25, alien.getPrecioOjo(), 0.0001);
    }

    @Test
    public void testPreciosConTamanioSuperior() {

        // Enviamos un tamaño mayor al permitido
        Alien alien = new Alien(50, "Rojo");

        // El constructor debe ajustarlo a 30
        assertEquals(30, alien.getTamanio());

        // Los precios deben calcularse sobre 30 y no sobre 50
        assertEquals(6, alien.getPrecioCuerpo(), 0.0001);
        assertEquals(3, alien.getPrecioExtremidad(), 0.0001);
        assertEquals(1.5, alien.getPrecioOjo(), 0.0001);
    }

    @Test
    public void testTamaniosInvalidos() {

        // Probamos valores negativos y cero
        Alien alien1 = new Alien(-10, "Verde");
        Alien alien2 = new Alien(0, "Azul");

        // Ambos deben ajustarse al tamaño mínimo
        assertEquals(5, alien1.getTamanio());
        assertEquals(5, alien2.getTamanio());
    }

    @Test
    public void testIndependenciaObjetos() {

        // Creamos dos objetos de la misma clase
        Alien alien1 = new Alien(10, "Verde");
        Alien alien2 = new Alien(25, "Rojo");

        // Verificamos que cada objeto conserve sus datos
        assertEquals(10, alien1.getTamanio());
        assertEquals("Verde", alien1.getColor());

        assertEquals(25, alien2.getTamanio());
        assertEquals("Rojo", alien2.getColor());

        // Cada objeto tiene sus propios precios
        assertEquals(2, alien1.getPrecioCuerpo(), 0.0001);
        assertEquals(5, alien2.getPrecioCuerpo(), 0.0001);
    }
}