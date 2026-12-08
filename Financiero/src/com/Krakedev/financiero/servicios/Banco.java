package com.Krakedev.financiero.servicios;

import com.Krakedev.financiero.entidades.Cliente;
import com.Krakedev.financiero.entidades.Cuenta;

public class Banco {

    // Atributo
    private int ultimoCodigo = 1000;

    // Constructor vacío
    public Banco() {

    }

    // Getter
    public int getUltimoCodigo() {
        return ultimoCodigo;
    }

    // Setter
    public void setUltimoCodigo(int ultimoCodigo) {
        this.ultimoCodigo = ultimoCodigo;
    }

    // Método para crear una cuenta de ahorros
    public Cuenta crearCuenta(Cliente cliente) {

        // Convertir el código de int a String
        String codigoStr = ultimoCodigo + "";

        // Incrementar el código
        ultimoCodigo++;

        // Crear un objeto Cuenta
        Cuenta cuenta = new Cuenta(codigoStr);

        // Asociar el cliente a la cuenta
        cuenta.setPropietario(cliente);

        // Retornar la cuenta creada
        return cuenta;
    }
}