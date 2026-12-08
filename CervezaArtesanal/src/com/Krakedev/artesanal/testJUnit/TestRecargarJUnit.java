package com.Krakedev.artesanal.testJUnit;

//import static org.junit.Assert.assertTrue;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import com.Krakedev.artesanal.Maquina;

public class TestRecargarJUnit {
	
	@Test
	public void testRecargaExitosa() {
	
		Maquina rubia = new Maquina("MAQ001", "Pilsener", "Cerveza fría", 0.02, 8000);
		boolean resultado = rubia.recargarCerveza(3000);
		//rubia.llenarMaquina();
		assertTrue(resultado);
		assertEquals(3000,  rubia.getCantidadActual(), 0.0001);
	}
	
	@Test
	public void testRecargaFallidaPorDesborde() {
	
		Maquina negra = new Maquina("MAQ001", "Club", "Cerveza fría", 0.03, 8000);
		negra.recargarCerveza(7000);
		boolean resultado = negra.recargarCerveza(1000);
		assertFalse(resultado);
		assertEquals(7000,  negra.getCantidadActual(), 0.0001);
	}
	
	@Test
	public void testCodigoMaquina() {

	    // Creamos una máquina con un código específico
	    Maquina rubia = new Maquina("MAQ001",
	            "Pilsener", "Cerveza fría", 0.02, 8000);

	    // Verificamos que el constructor asignó
	    // correctamente el código al atributo del objeto
	    assertEquals("MAQ001", rubia.getCodigo());
	}
	
}
