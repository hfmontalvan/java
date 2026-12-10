package com.Krakedev.herencia;

public class Hijo extends Padre {

    // Atributo propio de Hijo
    private int juguetes;

    // CONSTRUCTOR NUEVO
    public Hijo(String nombre, int virtudes,
                int defectos, int juguetes) {

        // Inicializamos los atributos definidos en Padre
        super(nombre, defectos, virtudes);

        // Inicializamos el atributo propio de Hijo
        this.juguetes = juguetes;
    }

    // CONSTRUCTOR ANTERIOR
    public Hijo(int virtudes, int defectos, int juguetes) {

        this("Sin nombre", virtudes, defectos, juguetes);
    }

    // Sobrescribimos el método ahorrar
    @Override
    public void ahorrar(double monto) {

        // Calculamos el 50% del monto recibido
        double montoAhorrado = monto * 0.5;

        // Invocamos al método de Padre
        super.ahorrar(montoAhorrado);
    }

    // Sobrescribimos el método toString
    @Override
    public String toString() {

        return "Hijo [" + super.toString()
                + ", juguetes=" + juguetes + "]";
    }
}