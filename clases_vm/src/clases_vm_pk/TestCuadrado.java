package clases_vm_pk;

public class TestCuadrado {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("===== objeto 1===========");
		Cuadrado c1 = new Cuadrado();
		c1.lado=3;
		double resultArea1 = c1.calcularArea();
		double resultPerimetro1 = c1.calcularPerimetro();
		System.out.println("LADO: " + c1.lado);
		System.out.println("El area es: " + resultArea1);
		System.out.println("El perimetro es: " + resultPerimetro1);
		
		System.out.println("===== objeto 2===========");
		Cuadrado c2 = new Cuadrado();
		c2.lado=4;
		double resultArea2 = c2.calcularArea();
		double resultPerimetro2 = c2.calcularPerimetro();
		System.out.println("LADO: " + c2.lado);
		System.out.println("El area es: " + resultArea2);
		System.out.println("El perimetro es: " + resultPerimetro2);
		
		System.out.println("===== objeto 3===========");
		Cuadrado c3 = new Cuadrado();
		c3.lado=5;
		double resultArea3 = c3.calcularArea();
		double resultPerimetro3 = c1.calcularPerimetro();
		System.out.println("LADO: " + c3.lado);
		System.out.println("El area es: " + resultArea3);
		System.out.println("El perimetro es: " + resultPerimetro3);
	
	}
	

}
