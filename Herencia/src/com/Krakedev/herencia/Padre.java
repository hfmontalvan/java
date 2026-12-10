package com.Krakedev.herencia;

public class Padre {
	private int defectos;
	private int virtudes;
	
	@Override
	public String toString() {
		return "Padre [defectos=" + defectos + ", virtudes=" + virtudes + "]";
	}
	
	//Constructor vacio 
	/*public Padre() {
		System.out.println("Soy el constructor vacio de la clase Padre");
	}*/
	
	public Padre(int defectos, int virtudes) {
		this.defectos = defectos;
		this.virtudes = virtudes;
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
	
	public void imprimir() {
		System.out.println("Virtudes son; " + virtudes);
		System.out.println("Defectos son; " + defectos);
	}
	
	//Metodo privado, no se puede heredar 
	private void guardarSecreto() {
		System.out.println("Esto no se hereda");
	}
}
