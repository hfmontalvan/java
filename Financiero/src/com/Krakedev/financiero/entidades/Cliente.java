package com.Krakedev.financiero.entidades;

public class Cliente {
	private String cedula;
	private String nombre;
	private String apellido;
	private Direccion direccionDomicilio;
	
	public Cliente(String cedula, String nombre, String apellido, Direccion direccionDomicilio) {
		this.cedula = cedula;
		this.nombre = nombre;
		this.apellido = apellido;
		this.direccionDomicilio = direccionDomicilio;
	}
	
	public Cliente() {
		
	}

	public String getCedula() {
		return cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	
	public void imprimir() {
		System.out.println("Cuenta Nro: " + cedula);
		System.out.println("Saldo actual es : " + nombre);
		System.out.println("El tipo de cuenta es : " + apellido);
	}

	
}
