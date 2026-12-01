package clases_vm_pk;

public class Rectangulo {
	
	private double base;
	private double altura;
		
	public Rectangulo(double base, double altura) {
		this.base = base;
		this.altura = altura;
	}
	public double calcularPerimetro() {
		double peri=2*(altura+base);
		return peri;
	}
	public double getAltura() {
		return altura;
	}
	public void setAltura(double altura) {
		this.altura = altura;
	}
	public double getBase() {
		return base;
	}
	public void setBase(double base) {
		this.base = base;
	}
}
