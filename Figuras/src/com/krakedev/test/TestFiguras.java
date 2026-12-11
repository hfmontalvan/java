package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Triangulo;

public class TestFiguras {

    public static void main(String[] args) {

       /* Figura figura = new Figura();
        figura.setNombre("Figura");
        figura.setColor("Azul");

        Cuadrado cuadrado = new Cuadrado();
        cuadrado.setNombre("Cuadrado");
        cuadrado.setColor("Rojo");

        Triangulo triangulo = new Triangulo();
        triangulo.setNombre("Triangulo");
        triangulo.setColor("Verde");*/
    	
        // Creamos objetos
        Figura figura = new Figura("Figura", "Azul");
        Cuadrado cuadrado = new Cuadrado("Cuadrado", "Rojo",5);
        Triangulo triangulo = new Triangulo("Triangulo", "Verde");

        // Al imprimir los objetos, Java invoca
        // automáticamente el método toString()
        System.out.println(figura);
        System.out.println(cuadrado);
        System.out.println(triangulo);
    }
}