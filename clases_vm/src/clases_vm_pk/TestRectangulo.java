package clases_vm_pk;

public class TestRectangulo {

	public static void main(String[] args) {
		
		System.out.println("===== objeto 1===========");
		//Crear objeto Rectangulo y envio de parametros al constructor
		Rectangulo rect1 = new Rectangulo(4,2);
		//rect1.setAltura(2);
		//rect1.setBase(4);
		double resultadoPerimetro = rect1.calcularPerimetro();
		System.out.println("EL perimetro es: " + resultadoPerimetro);
		
		System.out.println("===== objeto 2===========");
		//Crear objeto Rectangulo y envio de parametros al constructor
		Rectangulo rect2 = new Rectangulo(5,2);
		double resultadoPerimetro1 = rect2.calcularPerimetro();
		System.out.println("EL perimetro es: " + resultadoPerimetro1);
	
	}
}
