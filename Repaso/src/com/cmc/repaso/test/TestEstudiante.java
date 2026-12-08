package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Estudiante;

public class TestEstudiante {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// Creamos tres objetos de la clase Estudiante.
        Estudiante estudiante1 = new Estudiante("Carlos",70);
        Estudiante estudiante2 = new Estudiante("Maria",80);
        Estudiante estudiante3 = new Estudiante("Pedro",90);
        
        Estudiante estudiante4 = new Estudiante("DIEGO",85);
        Estudiante estudiante5 = new Estudiante("JOSE",70);
        Estudiante estudiante6 = new Estudiante("HENRY",95);
        
        // Invocamos el metodo calificar.
        estudiante1.calificar(9.5);
        estudiante2.calificar(6.5);
        estudiante3.calificar(8);
        
        // Invocamos el metodo calificar.
        estudiante4.calificar(9.0);
        estudiante5.calificar(9.0);
        estudiante6.calificar(5.0);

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
        
        // Consultamos los atributos mediante getters.
        System.out.println(estudiante4.getNombre()
                + " - " + estudiante4.getNota()
                + " - " + estudiante4.getResultado());

        System.out.println(estudiante5.getNombre()
                + " - " + estudiante5.getNota()
                + " - " + estudiante5.getResultado());

        System.out.println(estudiante6.getNombre()
                + " - " + estudiante6.getNota()
                + " - " + estudiante6.getResultado());
	}

}
