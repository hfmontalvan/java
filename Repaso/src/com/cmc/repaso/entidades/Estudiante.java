package com.cmc.repaso.entidades;

public class Estudiante {
	public String nombre;
	public double nota;
	public String resultado;
	public double asistencia;
	
	public String getNombre() {
		return nombre;
	}
/*	public void setNombre(String nombre) {
		this.nombre = nombre;
	}*/
	public double getNota() {
		return nota;
	}
/*	public void setNota(double nota) {
		this.nota = nota;
	}*/
	public String getResultado() {
		return resultado;
	}
	/*public void setResultado(String resultado) {
		this.resultado = resultado;
	}*/
	
	public Estudiante(String nombre, double asistencia) {
		this.nombre = nombre;
		this.asistencia = asistencia;
	}
	
	public void calificar(double nota) {
		this.nota = nota;
		/*if (nota<8) {
			this.resultado = "F";
		}else {
			this.resultado = "A";
		}*/
		if (nota>=8 && asistencia >=80) {
			this.resultado = "A";
		}else if (nota>=8 && asistencia<80) {
			this.resultado = "X";
		}else 
			this.resultado = "F";
	}
}
