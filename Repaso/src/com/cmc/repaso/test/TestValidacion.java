package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Validacion;

public class TestValidacion {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Validacion v = new Validacion();
		
		boolean resultado = v.validarMonto(1);
		boolean resultado1 = v.validarMonto(10);
		boolean resultado2= v.validarMonto(-1);
		
		System.out.println(resultado);
		System.out.println(resultado1);
		System.out.println(resultado2);
		
	}

}
