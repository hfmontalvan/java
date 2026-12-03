package com.cmc.repaso.test;

import com.cmc.repaso.entidades.Item;

public class TestItem {

    public static void main(String[] args) {

        // PRIMER OBJETO: MONITOR

        Item item1 = new Item();

        // Inicializamos sus atributos.
        item1.setNombre("Monitor");
        item1.setProductosActuales(20);

        // Mostramos el estado inicial.
        item1.imprimir();

        // Vendemos 5 monitores.
        item1.vender(5);
        item1.imprimir();

        // Nos devuelven 2 monitores.
        item1.devolver(2);
        item1.imprimir();

        // SEGUNDO OBJETO: TECLADO

        Item item2 = new Item();

        // Inicializamos sus atributos.
        item2.setNombre("Teclado");
        item2.setProductosActuales(20);

        // Mostramos el estado inicial.
        item2.imprimir();

        // Vendemos 8 teclados.
        item2.vender(8);
        item2.imprimir();

        // Nos devuelven 3 teclados.
        item2.devolver(3);
        item2.imprimir();
    }
}