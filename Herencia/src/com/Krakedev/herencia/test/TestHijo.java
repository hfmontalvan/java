package com.Krakedev.herencia.test;

import com.Krakedev.herencia.Hijo;

public class TestHijo {

	public static void main(String[] args) {
        // Creamos un objeto de tipo Hijo
        // 10 virtudes, 3 defectos y 20 juguetes
        Hijo hijo = new Hijo(10, 3, 20);

        // Imprimimos la información del objeto
        // Java invoca automáticamente toString()
        System.out.println(hijo);
	}

}
