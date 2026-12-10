package com.Krakedev.herencia.test;

import com.Krakedev.herencia.Hija;

public class TestHerencia {

	public static void main(String[] args) {
		
		Hija hija1 = new Hija("CARLOS",7,7);
		hija1.setVirtudes(6);
		hija1.setDefectos(2);
		hija1.imprimir();
		
		hija1.escucharBudBunny();
				
		/*int hija11 = hija1.getDefectos();
		System.out.println("Defectos " + hija11);
		System.out.println("Virtudes son; " + hija1.getVirtudes());
		System.out.println("Defectos son; " + hija1.getDefectos());*/

	}
	
}
