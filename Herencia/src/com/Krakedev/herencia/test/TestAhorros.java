package com.Krakedev.herencia.test;

import com.Krakedev.herencia.Padre;
import com.Krakedev.herencia.Hija;
import com.Krakedev.herencia.Hijo;

public class TestAhorros {

    public static void main(String[] args) {

        // OBJETO PADRE
        Padre padre = new Padre("Carlos", 2, 8);

        padre.ahorrar(100);

        System.out.println(padre);


        // OBJETO HIJA
        Hija hija = new Hija("Maria", 9, 3);

        hija.ahorrar(100);

        System.out.println(hija);


        // OBJETO HIJO
        Hijo hijo = new Hijo("Andres", 10, 4, 20);

        hijo.ahorrar(100);

        System.out.println(hijo);


        // VALIDACIÓN DE RESULTADOS
        System.out.println("--------------------------");

        System.out.println(padre.getNombre()
                + " ahorro: " + padre.getTotalAhorrado());

        System.out.println(hija.getNombre()
                + " ahorro: " + hija.getTotalAhorrado());

        System.out.println(hijo.getNombre()
                + " ahorro: " + hijo.getTotalAhorrado());
    }
}