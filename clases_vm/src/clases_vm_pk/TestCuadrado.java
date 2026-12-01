package clases_vm_pk;

public class TestCuadrado {

	public static void main(String[] args) {
		
		System.out.println("===== objeto 1===========");
		Cuadrado c1 = new Cuadrado(3); //Creo un objeto de la clase Cuadrado 
		//c1.setLado(3);//Asigno valor 3 al atributo de la clase Cuadrado 
		double resultArea1 = c1.calcularArea();//Llama al metodo calcularArea de la clase Cuadrado 
		double resultPerimetro1 = c1.calcularPerimetro();//Llama al metodo calcularPerimetro de la clase Cuadrado 
		System.out.println("LADO: " + c1.getLado());//Consulto el atributo Lado mediante getter y muestro
		System.out.println("El area es: " + resultArea1);
		System.out.println("El perimetro es: " + resultPerimetro1);
		
		System.out.println("===== objeto 2===========");
		Cuadrado c2 = new Cuadrado(4);//Creo un objeto de la clase Cuadrado 
		//c2.setLado(4);
		double resultArea2 = c2.calcularArea();
		double resultPerimetro2 = c2.calcularPerimetro();
		System.out.println("LADO: " + c2.getLado());
		System.out.println("El area es: " + resultArea2);
		System.out.println("El perimetro es: " + resultPerimetro2);
		
		System.out.println("===== objeto 3===========");
		Cuadrado c3 = new Cuadrado(5);//Creo un objeto de la clase Cuadrado 
		//c3.setLado(5);
		double resultArea3 = c3.calcularArea();
		double resultPerimetro3 = c3.calcularPerimetro();
		System.out.println("LADO: " + c3.getLado());
		System.out.println("El area es: " + resultArea3);
		System.out.println("El perimetro es: " + resultPerimetro3);
	}
}
