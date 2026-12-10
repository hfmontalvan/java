package com.Krakedev.herencia;

public class Hija extends Padre{
	
	//Constructor nuevo
	public Hija(String nombre, int virtudes, int defectos) {
		super(nombre, defectos, virtudes);
	}
	
	public void escucharBudBunny() {
		System.out.println("Este es un metodo de la clase Hija..");

	}

    // Sobrescritura del método toString()
    @Override
    public String toString() {

        return "Hija [" + super.toString() + "]";
    }
}

	//constructor vacio 
	/*public Hija() {
		super(); //Super llama al constructor vacio de la clase Padre
	}*/
	

