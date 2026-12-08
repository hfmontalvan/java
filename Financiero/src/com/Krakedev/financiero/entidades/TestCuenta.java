package com.Krakedev.financiero.entidades;

public class TestCuenta {

	public static void main(String[] args) {

		System.out.println("======== OBJETO 1==============");

		Cuentas c1 = new Cuentas("0032");
		c1.imprimir();
		
		System.out.println("======== nuevos datos==============");
		c1.setId("0040");
		c1.setSaldoActual(40.32);
		c1.setTipo("C");
		c1.imprimir();

		System.out.println("======== otro datos==============");
		System.out.println("Nuevo saldo: " + c1.getSaldoActual());
	}
}
