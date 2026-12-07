package paquete.Aliens;

public class Alien {
	private int tamanio;
	private String color;
	private int numeroOjos;
	private int numeroBrazos;
	private int numeroPies;
	private double precioExtremidad;
	private double precioOjo;
	private double precioCuerpo;
	
	private double precioTotal;
	
	public Alien(int tamanio, String color) {

		this.precioTotal = 0;
		
	    // Validamos el tamaño mínimo
	    if (tamanio < 5) {

	        this.tamanio = 5;

	    // Validamos el tamaño máximo
	    } else if (tamanio > 30) {

	        this.tamanio = 30;

	    } else {

	        // El tamaño recibido es válido
	        this.tamanio = tamanio;
	    }

	    // Asignamos el color recibido al atributo
	    this.color = color;

	    // El Alien inicialmente no tiene extremidades ni ojos
	    this.numeroOjos = 0;
	    this.numeroBrazos = 0;
	    this.numeroPies = 0;

	    // Calculamos los precios utilizando el tamaño validado
	    this.precioCuerpo = this.tamanio * 0.20;
	    this.precioExtremidad = this.tamanio * 0.10;
	    this.precioOjo = this.tamanio * 0.05;
	}

	public int getTamanio() {
		return tamanio;
	}

	public String getColor() {
		return color;
	}

	public int getNumeroOjos() {
		return numeroOjos;
	}

	public int getNumeroBrazos() {
		return numeroBrazos;
	}

	public int getNumeroPies() {
		return numeroPies;
	}

	public double getPrecioExtremidad() {
		return precioExtremidad;
	}

	public double getPrecioOjo() {
		return precioOjo;
	}

	public double getPrecioCuerpo() {
		return precioCuerpo;
	}
	
	// Permite consultar el precio total del objeto
	public double getPrecioTotal() {
	    return precioTotal;
	}
	
	public void imprimir() {

	    // Mostramos las características del objeto
	    System.out.println("Tamaño: " + tamanio + " cm");
	    System.out.println("Color: " + color);
	    System.out.println("Número de ojos: " + numeroOjos);
	    System.out.println("Número de brazos: " + numeroBrazos);
	    System.out.println("Número de pies: " + numeroPies);

	    // Mostramos los precios calculados
	    System.out.println("Precio cuerpo: $" + precioCuerpo);
	    System.out.println("Precio extremidad: $" + precioExtremidad);
	    System.out.println("Precio ojo: $" + precioOjo);

	    System.out.println("Precio total: $" + precioTotal);
	    
	    System.out.println("-------------------------");
	}
	
	public boolean agregarBrazos(int cantidad) {

	    // Calculamos las extremidades actuales
	    int totalExtremidades = numeroBrazos + numeroPies;

	    // Verificamos que la cantidad sea positiva
	    // y que no supere el espacio disponible
	    if (cantidad > 0 && cantidad <= 10 - totalExtremidades) {

	        // Incrementamos el número de brazos
	        this.numeroBrazos = this.numeroBrazos + cantidad;

	        //recalculamos el precio total
	        calcularPrecioTotal();
	        
	        // Operación exitosa
	        return true;

	    } else {

	        // Operación rechazada
	        return false;
	    }
	}
	
	public boolean agregarPiernas(int cantidad) {

	    // Calculamos las extremidades actuales
	    int totalExtremidades = numeroBrazos + numeroPies;

	    // Validamos que no se supere el máximo permitido
	    if (cantidad > 0 && cantidad <= 10 - totalExtremidades) {

	        // Incrementamos el número de piernas
	        this.numeroPies = this.numeroPies + cantidad;

	     // Recalculamos el precio total
	        calcularPrecioTotal();
	        
	        // Operación exitosa
	        return true;

	    } else {

	        // Operación rechazada
	        return false;
	    }
	}
	
	public boolean agregarOjos(int cantidad) {

	    // Variable local para almacenar el límite de ojos
	    int limiteOjos;

	    // Determinamos el límite según el tamaño del Alien
	    if (tamanio <= 10) {

	        limiteOjos = 3;

	    } else if (tamanio <= 20) {

	        limiteOjos = 5;

	    } else {

	        limiteOjos = 7;
	    }

	    // Validamos la cantidad solicitada y los ojos disponibles
	    if (cantidad > 0 && cantidad <= limiteOjos - numeroOjos) {

	        // Actualizamos el atributo del objeto
	        this.numeroOjos = this.numeroOjos + cantidad;

	        // Recalculamos el precio total
	        calcularPrecioTotal();
	        
	        // Operación exitosa
	        return true;

	    } else {

	        // Operación rechazada
	        return false;
	    }
	}
	
	private void calcularPrecioTotal() {

	    // Calculamos el número total de extremidades
	    int totalExtremidades = numeroBrazos + numeroPies;

	    // Calculamos el precio total del objeto
	    this.precioTotal = precioCuerpo
	            + (totalExtremidades * precioExtremidad)
	            + (numeroOjos * precioOjo);
	}
}
