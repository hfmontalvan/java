package com.Krakedev.herencia.test;

import java.util.ArrayList;

import com.Krakedev.herencia.Hija;

public class TestArrayList {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
			ArrayList<Hija> listaDeHijas  = new ArrayList <Hija>();
			
			Hija hija1 = new Hija("JOSE",2,2);
			hija1.setDefectos(2);
			hija1.setVirtudes(4);
			listaDeHijas.add(hija1);
						
			Hija hija2 = new Hija("MARIA",3,3);
			hija2.setDefectos(6);
			hija2.setVirtudes(1);
			listaDeHijas.add(hija2);
			
			Hija hija3 = new Hija("LUIS",1,1);
			hija3.setDefectos(6);
			hija3.setVirtudes(1);
			listaDeHijas.add(hija3);
			
			System.out.println(listaDeHijas);
	}

}
