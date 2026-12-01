package clases_vm_pk;

public class TestRectangulo {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("===== objeto 1===========");
		Rectangulo rect1 = new Rectangulo();
//		rect1.altura=2;
		rect1.setAltura(2);
//		rect1.base=4;
		rect1.setBase(4);
		double resultadoPerimetro = rect1.calcularPerimetro();
		System.out.println("EL perimetro es: " + resultadoPerimetro);
		
		System.out.println("===== objeto 2===========");
		Rectangulo rect2 = new Rectangulo();
		//rect2.altura=4;
		rect2.setAltura(4);
		//rect2.base=5;
		rect2.setBase(5);
		double resultadoPerimetro1 = rect2.calcularPerimetro();
		System.out.println("EL perimetro es: " + resultadoPerimetro1);
		
		
	}

}
