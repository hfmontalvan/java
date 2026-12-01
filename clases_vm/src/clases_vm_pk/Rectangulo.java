package clases_vm_pk;

public class Rectangulo {
	
	private double altura;
	private double base;
	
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
