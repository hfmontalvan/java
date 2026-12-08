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
}