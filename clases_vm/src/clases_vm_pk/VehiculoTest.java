package clases_vm_pk;

public class VehiculoTest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Vehiculo v;
		v = new Vehiculo();
		
		System.out.println("=====Vehiculo 1 Creado=====");
		System.out.println("Anio: " + v.getAnio());
		System.out.println("Marca: " + v.getMarca());
		System.out.println("Modelo: " + v.getModelo());
		
		System.out.println("Vehiculo 1 = Valores asignados");
		v.setAnio("2022");
		v.setMarca("TOYOTA");
		v.setModelo("YARIS");
		
		System.out.println("Anio: " + v.getAnio());
		System.out.println("Marca: " + v.getMarca());
		System.out.println("Modelo: " + v.getModelo());
	
			
		System.out.println("=====Vehiculo 2 Creado=====");
		
		Vehiculo v1;
		v1 = new Vehiculo();

		v1.setAnio("2026");
		v1.setMarca("KIA");
		v1.setModelo("CERATO");
		
		System.out.println("Anio: " + v.getAnio());
		System.out.println("Marca: " + v.getMarca());
		System.out.println("Modelo: " + v.getModelo());
		
	
		System.out.println("=======Vehiculo 3 Creado=======");
		
		Vehiculo v2 = new Vehiculo();
		
		v2.setAnio("2027");
		v2.setMarca("HYNDAY");
		v2.setModelo("TUCSON");

		System.out.println("Anio: " + v.getAnio());
		System.out.println("Marca: " + v.getMarca());
		System.out.println("Modelo: " + v.getModelo());
		
	}

}
