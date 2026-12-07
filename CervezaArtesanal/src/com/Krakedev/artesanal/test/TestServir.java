package com.Krakedev.artesanal.test;

import com.Krakedev.artesanal.Maquina;

public class TestServir {

	public static void main(String[] args) {

		Maquina rubia = new Maquina("MAQ001", "Pilsener", "Cerveza fría", 0.02, 8000);
		System.out.println("============ESTADO INICIAL====================");
		rubia.imprimir();
		
		/*System.out.println("============ESTADO INICIAL====================");
		rubia.llenarMaquina();
		rubia.imprimir();*/
		
		System.out.println("============SERVIR 1000 ML====================");
		double valor;
		valor = rubia.servirCerveza(1000);
		System.out.println("Valor a pagar: " + valor);

		
	}

}
