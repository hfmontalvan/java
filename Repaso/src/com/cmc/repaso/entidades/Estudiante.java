package com.cmc.repaso.entidades;

public class Estudiante {
	public String nombre;
	public double nota;
	public String resultado;
	
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public double getNota() {
		return nota;
	}
	public void setNota(double nota) {
		this.nota = nota;
	}
	public String getResultado() {
		return resultado;
	}
	public void setResultado(String resultado) {
		this.resultado = resultado;
	}
	public Estudiante(String nombre) {
		this.nombre = nombre;
	}
	public void calificar(double nota) {
		this.nota = nota;
		if (nota<8) {
			this.resultado = "F";
		}else {
			this.resultado = "A";
		}
	}
}
