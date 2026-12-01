package clases_vm_pk;

public class TestRestaurante {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.println("======RESTAURANTE 1======");
		Restaurante rest1 = new Restaurante();
		rest1.setNombre("LOLITA");
		rest1.setDireccion("LOJA");
		rest1.setCalificacion(10);
		
		System.out.println("Nombre: "+ rest1.getNombre());
		System.out.println("Direccion: "+ rest1.getDireccion());
		System.out.println("Calificacion: "+ rest1.getCalificacion());
		
		
		System.out.println("======RESTAURANTE 2======");
		Restaurante rest2 = new Restaurante();
		rest2.setNombre("CENTRAL");
		rest2.setDireccion("CUENCA");
		rest2.setCalificacion(9.8);
		
		System.out.println("Nombre: "+ rest2.getNombre());
		System.out.println("Direccion: "+ rest2.getDireccion());
		System.out.println("Calificacion: "+ rest2.getCalificacion());
		
		

	}

}
