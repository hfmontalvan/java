package clearminds.cuentas;

public class Cuenta {
	// Atributos privados: aplicamos encapsulamiento
    private String id;
    private String tipo = "A";
    private double saldo;
    
    // Constructor 1: recibe únicamente el id
    public Cuenta(String id) {
        this.id = id;
    }

    // Constructor 2: recibe todos los parámetros
    public Cuenta(String id, String tipo, double saldo) {
        this.id = id;
        this.tipo = tipo;
        this.saldo = saldo;
    }

	public String getId() {
		return id;
	}
	// El id no debe poder modificarse desde otras clases
	/*public void setId(String id) {
		this.id = id;
	}*/

	public String getTipo() {
		return tipo;
	}

	public void setTipo(String tipo) {
		this.tipo = tipo;
	}

	public double getSaldo() {
		return saldo;
	}

	public void setSaldo(double saldo) {
		this.saldo = saldo;
	}
    
	public void imprimir() {
	    System.out.println("************************");
	    System.out.println("         CUENTA");
	    System.out.println("************************");
	    System.out.println("Numero de Cuenta: " + id);
	    System.out.println("Tipo: " + tipo);
	    System.out.println("Saldo: USD " + saldo);
	    System.out.println("************************");
	}
	public void imprimirConMiEstilo() {
	    System.out.println("==========================");
	    System.out.println("     INFORMACION BANCARIA");
	    System.out.println("==========================");
	    System.out.println("Cuenta : " + id);
	    System.out.println("Tipo   : " + tipo);
	    System.out.println("Saldo  : $" + saldo);
	    System.out.println("==========================");
	}
	
}
