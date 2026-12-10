package com.Krakedev.herencia;

public class Hija extends Padre{
	
	public Hija(int virtudes, int defectos) {
		super(virtudes, defectos);
	}
	
	public void escucharBudBunny() {
		System.out.println("Este es un metodo de la clase Hija..");

	}

	@Override
	public String toString() {
		return "Hija [toString()=" + super.toString() + ", getDefectos()=" + getDefectos() + ", getVirtudes()="
				+ getVirtudes() + ", getClass()=" + getClass() + ", hashCode()=" + hashCode() + "]";
	}
	//constructor vacio 
	/*public Hija() {
		super(); //Super llama al constructor vacio de la clase Padre
	}*/
	
}
