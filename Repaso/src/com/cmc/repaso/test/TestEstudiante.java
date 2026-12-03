package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Estudiante;

public class TestEstudiante {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		// Creamos tres objetos de la clase Estudiante.
        Estudiante estudiante1 = new Estudiante("Carlos");
        Estudiante estudiante2 = new Estudiante("Maria");
        Estudiante estudiante3 = new Estudiante("Pedro");

        // Invocamos el metodo calificar.
        estudiante1.calificar(9.5);
        estudiante2.calificar(6.5);
        estudiante3.calificar(8);

        // Consultamos los atributos mediante getters.
        System.out.println(estudiante1.getNombre()
                + " - " + estudiante1.getNota()
                + " - " + estudiante1.getResultado());

        System.out.println(estudiante2.getNombre()
                + " - " + estudiante2.getNota()
                + " - " + estudiante2.getResultado());

        System.out.println(estudiante3.getNombre()
                + " - " + estudiante3.getNota()
                + " - " + estudiante3.getResultado());
	}

}
