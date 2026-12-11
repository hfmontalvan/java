package com.krakedev.figuras;

public class Rectangulo extends Figura {

    private int base;
    private int altura;

    public Rectangulo(String nombre, String color, int base, int altura) {
        super(nombre, color);
        this.base = base;
        this.altura = altura;
    }

    public int getBase() {
        return base;
    }

    public void setBase(int base) {
        this.base = base;
    }

    public int getAltura() {
        return altura;
    }

    public void setAltura(int altura) {
        this.altura = altura;
    }

    // Sobrescribimos el método heredado de Figura
    @Override
    public int calcularPerimetro() {

        // Fórmula específica del rectángulo
        return 2 * base + 2 * altura;
    }
}