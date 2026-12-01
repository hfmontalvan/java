package clases_vm_pk;

public class TestPlato {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("======OBJETO PLATO 1======");
		Plato platoA = new Plato(); 
		platoA.setNombre("CECINA"); 
		platoA.setTipo("a la carta");
		platoA.setPrecio(12.50);
		platoA.setDisponible(true);
		System.out.println("Nombre: " + platoA.getNombre());
		System.out.println("Tipo: " + platoA.getTipo());
		System.out.println("Precio: " + platoA.getPrecio());
		System.out.println("Disponible: " + platoA.getDisponible());
		
		System.out.println("======OBJETO PLATO 2======");
		
		Plato platoB = new Plato();
		platoB.setNombre("FRITADA");
		platoB.setTipo("A LA CARTA");
		platoB.setPrecio(15);
		platoB.setDisponible(true);
		
		System.out.println("Nombre: " + platoB.getNombre());
		System.out.println("Tipo: " + platoB.getTipo());
		System.out.println("Precio: " + platoB.getPrecio());
		System.out.println("Disponible: " + platoB.getDisponible());
		
		System.out.println("======OBJETO PLATO 3======");
		Plato platoC = new Plato();
		System.out.println("Nombre: " + platoC.getNombre());
		System.out.println("Tipo: " + platoC.getTipo());
		System.out.println("Precio: " + platoC.getPrecio());
		System.out.println("Disponible: " + platoC.getDisponible());
		System.out.println("");

		platoC.setNombre("FRITADA");
		platoC.setTipo("A LA CARTA");
		platoC.setPrecio(15);
		platoC.setDisponible(false);
		
		System.out.println("VALORES ASIGNADOS A LOS ATRIBUTOS");	
		System.out.println("Nombre: " + platoC.getNombre());
		System.out.println("Tipo: " + platoC.getTipo());
		System.out.println("Precio: " + platoC.getPrecio());
		System.out.println("Disponible: " + platoC.getDisponible());
		
	}

}
