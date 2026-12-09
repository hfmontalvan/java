package com.Krakedev.financiero.testJUnit;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.Test;

import com.Krakedev.financiero.entidades.Cliente;
import com.Krakedev.financiero.entidades.Cuenta;
import com.Krakedev.financiero.servicios.Banco;

public class TestBancoJUnit {

    @Test
    public void testCrearCuenta() {

        // Crear un objeto Banco
        Banco banco = new Banco();

        // Crear un objeto Cliente
        Cliente cliente = new Cliente();

        // Crear tres cuentas
        Cuenta c1 = banco.crearCuenta(cliente);
        Cuenta c2 = banco.crearCuenta(cliente);
        Cuenta c3 = banco.crearCuenta(cliente);

        // Validar que los códigos sean consecutivos
        assertEquals("1000", c1.getId());
        assertEquals("1001", c2.getId());
        assertEquals("1002", c3.getId());
    }
    
    @Test
    public void testDepositoValido() {

        Banco banco = new Banco();
        Cliente cliente = new Cliente();
        Cuenta cuenta = banco.crearCuenta(cliente);

        // Realizar un depósito de 100 dólares
        boolean resultado = banco.depositar(100, cuenta);

        // Verificar que el depósito fue exitoso
        assertTrue(resultado);

        // Verificar el saldo de la cuenta
        assertEquals(100.0, cuenta.getSaldoActual(), 0.001);
    }
    
    @Test
    public void testDepositoNegativo() {

        Banco banco = new Banco();
        Cliente cliente = new Cliente();
        Cuenta cuenta = banco.crearCuenta(cliente);

        cuenta.setSaldoActual(100);

        // Intentar depositar un monto negativo
        boolean resultado = banco.depositar(-50, cuenta);

        // Verificar que el depósito fue rechazado
        assertFalse(resultado);

        // Verificar que el saldo no cambió
        assertEquals(100.0, cuenta.getSaldoActual(), 0.001);
    }
    
    @Test
    public void testDepositoCero() {

        Banco banco = new Banco();
        Cliente cliente = new Cliente();
        Cuenta cuenta = banco.crearCuenta(cliente);

        cuenta.setSaldoActual(100);

        // Intentar depositar cero dólares
        boolean resultado = banco.depositar(0, cuenta);

        // Verificar que el depósito fue rechazado
        assertFalse(resultado);

        // Verificar que el saldo no cambió
        assertEquals(100.0, cuenta.getSaldoActual(), 0.001);
    }
    
    @Test
    public void testRetiroValido() {

        Banco banco = new Banco();
        Cliente cliente = new Cliente();
        Cuenta cuenta = banco.crearCuenta(cliente);

        cuenta.setSaldoActual(500);

        boolean resultado = banco.retirar(100, cuenta);

        assertTrue(resultado);
        assertEquals(400.0, cuenta.getSaldoActual(), 0.001);
    }
    
    @Test
    public void testRetiroSaldoInsuficiente() {

        Banco banco = new Banco();
        Cliente cliente = new Cliente();
        Cuenta cuenta = banco.crearCuenta(cliente);

        cuenta.setSaldoActual(500);

        boolean resultado = banco.retirar(600, cuenta);

        assertFalse(resultado);
        assertEquals(500.0, cuenta.getSaldoActual(), 0.001);
    }
    
    @Test
    public void testRetiroNegativo() {

        Banco banco = new Banco();
        Cliente cliente = new Cliente();
        Cuenta cuenta = banco.crearCuenta(cliente);

        cuenta.setSaldoActual(500);

        boolean resultado = banco.retirar(-100, cuenta);

        assertFalse(resultado);
        assertEquals(500.0, cuenta.getSaldoActual(), 0.001);
    }
    
    @Test
    public void testRetiroCero() {

        Banco banco = new Banco();
        Cliente cliente = new Cliente();
        Cuenta cuenta = banco.crearCuenta(cliente);

        cuenta.setSaldoActual(500);

        boolean resultado = banco.retirar(0, cuenta);

        assertFalse(resultado);
        assertEquals(500.0, cuenta.getSaldoActual(), 0.001);
    }
    
    @Test
    public void testRetiroSaldoCompleto() {

        Banco banco = new Banco();
        Cliente cliente = new Cliente();
        Cuenta cuenta = banco.crearCuenta(cliente);

        cuenta.setSaldoActual(500);

        boolean resultado = banco.retirar(500, cuenta);

        assertTrue(resultado);
        assertEquals(0.0, cuenta.getSaldoActual(), 0.001);
    }
    
    @Test
    public void testTransferenciaExitosa() {

        Banco banco = new Banco();

        // Creamos dos objetos de tipo Cuenta
        Cuenta origen = new Cuenta("1000");
        Cuenta destino = new Cuenta("1001");

        // Establecemos los saldos iniciales
        origen.setSaldoActual(500);
        destino.setSaldoActual(200);

        // Ejecutamos la transferencia
        boolean resultado = banco.transferir(100, origen, destino);

        // Verificamos que la transferencia fue exitosa
        assertTrue(resultado);

        // Verificamos los saldos finales
        assertEquals(400.0, origen.getSaldoActual(), 0.001);
        assertEquals(300.0, destino.getSaldoActual(), 0.001);
    }
    
    @Test
    public void testTransferenciaSaldoInsuficiente() {

        Banco banco = new Banco();

        Cuenta origen = new Cuenta("1000");
        Cuenta destino = new Cuenta("1001");

        origen.setSaldoActual(50);
        destino.setSaldoActual(200);

        // Intentamos transferir más dinero del disponible
        boolean resultado = banco.transferir(100, origen, destino);

        // La transferencia debe ser rechazada
        assertFalse(resultado);

        // Los saldos no deben modificarse
        assertEquals(50.0, origen.getSaldoActual(), 0.001);
        assertEquals(200.0, destino.getSaldoActual(), 0.001);
    }
    
    @Test
    public void testTransferenciaMontoNegativo() {

        Banco banco = new Banco();

        Cuenta origen = new Cuenta("1000");
        Cuenta destino = new Cuenta("1001");

        origen.setSaldoActual(500);
        destino.setSaldoActual(200);

        boolean resultado = banco.transferir(-100, origen, destino);

        assertFalse(resultado);

        assertEquals(500.0, origen.getSaldoActual(), 0.001);
        assertEquals(200.0, destino.getSaldoActual(), 0.001);
    }
    
    @Test
    public void testTransferenciaMontoCero() {

        Banco banco = new Banco();

        Cuenta origen = new Cuenta("1000");
        Cuenta destino = new Cuenta("1001");

        origen.setSaldoActual(500);
        destino.setSaldoActual(200);

        boolean resultado = banco.transferir(0, origen, destino);

        assertFalse(resultado);

        assertEquals(500.0, origen.getSaldoActual(), 0.001);
        assertEquals(200.0, destino.getSaldoActual(), 0.001);
    }
    
    
}