package clearminds.cuentas.test;

import clearminds.cuentas.Cuenta;

public class TestCuenta {

	public static void main(String[] args) {
		// Objeto 1: utilizamos el constructor con un parámetro
        Cuenta cuenta1 = new Cuenta("03476");
        cuenta1.setSaldo(675);

        // Objeto 2: utilizamos el constructor completo
        Cuenta cuenta2 = new Cuenta("03476", "C", 98);

        // Objeto 3: utilizamos el constructor con un parámetro
        Cuenta cuenta3 = new Cuenta("03476");
        cuenta3.setTipo("C");

        // Visualizamos los valores de los tres objetos
        System.out.println("-------- Valores Iniciales ---------");

        cuenta1.imprimir();
        cuenta2.imprimir();
        cuenta3.imprimir();
        
     // Modificamos los atributos de los objetos existentes
        cuenta1.setSaldo(1000);
        cuenta1.setTipo("C");

        cuenta2.setSaldo(500);
        cuenta2.setTipo("A");

        cuenta3.setSaldo(250);
        cuenta3.setTipo("A");

        // Imprimimos los valores modificados
        System.out.println("-------- Valores Modificados --------");

        cuenta1.imprimir();
        cuenta2.imprimir();
        cuenta3.imprimir();
        
        // Objeto 4: constructor con un parámetro
        Cuenta cuenta4 = new Cuenta("03477");
        cuenta4.setSaldo(800);

        // Objeto 5: constructor completo
        Cuenta cuenta5 = new Cuenta("03478", "C", 1500);

        // Objeto 6: constructor completo
        Cuenta cuenta6 = new Cuenta("03479", "A", 2000);

        // Imprimimos utilizando nuestro método personalizado
        System.out.println("-------- Nuevas Cuentas --------");

        cuenta4.imprimirConMiEstilo();
        cuenta5.imprimirConMiEstilo();
        cuenta6.imprimirConMiEstilo();
        
	}

}
