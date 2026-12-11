package com.krakedev.test;

import com.krakedev.figuras.Figura;
import com.krakedev.figuras.Cuadrado;
import com.krakedev.figuras.Rectangulo;
import com.krakedev.figuras.Graficador;

public class TestGraficar {

    public static void main(String[] args) {

        Graficador graficador = new Graficador();
        Figura f1 = new Cuadrado("CUADRADO", "ROJO", 5);
        Figura f2 = new Rectangulo("RECTANGULO", "AZUL", 4, 6);

        // Enviamos diferentes objetos al mismo método
        graficador.graficar(f1);
        graficador.graficar(f2);

        // Imprimimos los perímetros para comprobar el polimorfismo
        System.out.println("Perimetro f1: " + f1.calcularPerimetro());

        System.out.println("Perimetro f2: " + f2.calcularPerimetro());
    }
}