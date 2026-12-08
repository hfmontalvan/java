package paquete.Aliens.testJUnit;

// Importamos los métodos de JUnit 5
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

// Importamos nuestra clase de negocio
import paquete.Aliens.Alien;

public class TestConstructoresJUnit {

    @Test
    public void testAsignacionAtributos() {

        // Creamos un objeto Alien
        Alien alien = new Alien(20, "Verde");

        // Verificamos los atributos asignados
        assertEquals(20, alien.getTamanio());
        assertEquals("Verde", alien.getColor());

        // Verificamos que inicialmente no tenga extremidades ni ojos
        assertEquals(0, alien.getNumeroOjos());
        assertEquals(0, alien.getNumeroBrazos());
        assertEquals(0, alien.getNumeroPies());
    }

    @Test
    public void testTamanioMinimo() {

        // Enviamos un tamaño inferior al permitido
        Alien alien = new Alien(2, "Azul");

        // El constructor debe ajustar el tamaño a 5
        assertEquals(5, alien.getTamanio());
    }

    @Test
    public void testTamanioMaximo() {

        // Enviamos un tamaño superior al permitido
        Alien alien = new Alien(40, "Morado");

        // El constructor debe ajustar el tamaño a 30
        assertEquals(30, alien.getTamanio());
    }

    @Test
    public void testCalculoPrecios() {

        // Creamos un Alien de 20 cm
        Alien alien = new Alien(20, "Verde");

        // Precio cuerpo: 20 * 20% = 4
        assertEquals(4, alien.getPrecioCuerpo(), 0.0001);

        // Precio extremidad: 20 * 10% = 2
        assertEquals(2, alien.getPrecioExtremidad(), 0.0001);

        // Precio ojo: 20 * 5% = 1
        assertEquals(1, alien.getPrecioOjo(), 0.0001);
    }
}