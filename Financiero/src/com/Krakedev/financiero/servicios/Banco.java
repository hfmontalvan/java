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
    
    public boolean depositar(double monto, Cuenta cuenta) {

        // Validar que el monto sea mayor a cero
        if (monto > 0) {

            // Obtener el saldo actual de la cuenta
            double saldo = cuenta.getSaldoActual();

            // Sumar el monto del depósito
            saldo = saldo + monto;

            // Actualizar el saldo de la cuenta
            cuenta.setSaldoActual(saldo);

            // Depósito exitoso
            return true;

        } else {

            // Depósito rechazado
            return false;
        }
    }
    
    public boolean retirar(double monto, Cuenta cuenta) {

        // Validar el monto y el saldo disponible
        if (monto > 0 && monto <= cuenta.getSaldoActual()) {

            // Obtener el saldo actual
            double saldo = cuenta.getSaldoActual();

            // Restar el monto del retiro
            saldo = saldo - monto;

            // Actualizar el saldo de la cuenta
            cuenta.setSaldoActual(saldo);

            // Retiro exitoso
            return true;

        } else {

            // Retiro rechazado
            return false;
        }
    }
    
    public boolean transferir(double monto, Cuenta origen, Cuenta destino) {

        // Primero intentamos retirar el dinero de la cuenta origen
        if (retirar(monto, origen)) {

            // Si el retiro fue exitoso, depositamos en la cuenta destino
            depositar(monto, destino);

            return true;
        }

        // Si el retiro falló, no realizamos la transferencia
        return false;
    }
    
    public boolean cobrarMantenimiento(Cuenta c1, double montoaCobrar){
    	if (montoaCobrar > 0 && c1.getSaldoActual() >= montoaCobrar) {
    		double varible = c1.getSaldoActual() - montoaCobrar;
    		return true;
    	}else {
    		return false;
    	}
    }
    
}