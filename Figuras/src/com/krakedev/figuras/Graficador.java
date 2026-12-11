package com.krakedev.figuras;

public class Graficador {

    public void graficar(Figura figura) {

        System.out.println("Graficando "
                + figura.getNombre()
                + " de color "
                + figura.getColor());

        // Java ejecuta el método correspondiente
        // al tipo real del objeto recibido
        figura.calcularPerimetro();
    }
}