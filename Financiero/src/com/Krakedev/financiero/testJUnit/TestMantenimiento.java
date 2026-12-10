package com.Krakedev.financiero.testJUnit;

import com.Krakedev.financiero.entidades.Cuenta;
import com.Krakedev.financiero.servicios.Banco;

public class TestMantenimiento {

	public static void main(String[] args) {
		
		Cuenta cuenta1 = new Cuenta("0010");
		
		Banco banco1 = new Banco();
		
		banco1.depositar(50, cuenta1);
		boolean resultado = banco1.cobrarMantenimiento(cuenta1, 100);
		System.out.println("El resultado es: " + resultado);
	}

}
