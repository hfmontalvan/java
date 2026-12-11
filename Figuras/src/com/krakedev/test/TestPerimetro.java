package com.krakedev.test;

import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Rectangulo;

public class TestPerimetro {

    public static void main(String[] args) {

        // Creamos un cuadrado con lado de 5
        Cuadrado cuadrado = new Cuadrado("CUADRADO", "ROJO", 5);

        // Creamos un rectangulo con base 8 y altura 4
        Rectangulo rectangulo = new Rectangulo("RECTANGULO", "VERDE", 8, 4);

        // Invocamos el método de la clase Cuadrado
        int perimetroCuadrado = cuadrado.calcularPerimetro();

        // Invocamos el método de la clase Rectangulo
        int perimetroRectangulo = rectangulo.calcularPerimetro();

        // Imprimimos los resultados
        System.out.println("Perimetro del cuadrado: " + perimetroCuadrado);

        System.out.println("Perimetro del rectangulo: " + perimetroRectangulo);
    }
}