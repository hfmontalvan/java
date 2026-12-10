package com.Krakedev.herencia;

public class Padre {
	
	// Nuevo atributo para almacenar el dinero ahorrado
	private String nombre;
	
	private int defectos;
	private int virtudes;
	// Nuevo atributo para almacenar el dinero ahorrado
	private double totalAhorrado;

	
	@Override
	public String toString() {

	    return "Padre [nombre=" + nombre
	            + ", defectos=" + defectos
	            + ", virtudes=" + virtudes
	            + ", totalAhorrado=" + totalAhorrado + "]";
	}
	
	//Constructor vacio 
	/*public Padre() {
		System.out.println("Soy el constructor vacio de la clase Padre");
	}*/
	
	//constructor con parametros 
	public Padre(String nombre, int defectos, int virtudes) {

	    this.nombre = nombre;
	    this.defectos = defectos;
	    this.virtudes = virtudes;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getDefectos() {
		return defectos;
	}
	public void setDefectos(int defectos) {
		this.defectos = defectos;
	}
	public int getVirtudes() {
		return virtudes;
	}
	public void setVirtudes(int virtudes) {
		this.virtudes = virtudes;
	}
	
	public double getTotalAhorrado() {
		return totalAhorrado;
	}

	public void setTotalAhorrado(double totalAhorrado) {
		this.totalAhorrado = totalAhorrado;
	}

	public void imprimir() {
		System.out.println("Virtudes son; " + virtudes);
		System.out.println("Defectos son; " + defectos);
	}
	
	//Metodo privado, no se puede heredar 
	private void guardarSecreto() {
		System.out.println("Esto no se hereda");
	}
	
	// Permite acumular dinero en el ahorro del objeto
	public void ahorrar(double monto) {
		totalAhorrado = totalAhorrado + monto;
	}
	
}
