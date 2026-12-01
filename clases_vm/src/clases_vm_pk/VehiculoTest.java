package clases_vm_pk;

public class VehiculoTest {

	public static void main(String[] args) {

		System.out.println("=====Vehiculo 1 Creado=====");
		
		Vehiculo v = new Vehiculo("TOYOTA","YARIS", "2022", 30000);
				
		System.out.println("Marca: " + v.getMarca());
		System.out.println("Modelo: " + v.getModelo());
		System.out.println("Anio: " + v.getAnio());
		System.out.println("Anio: " + v.getValor());
		
		
		//System.out.println("Vehiculo 1 = Valores asignados");
		//v.setAnio("2022");
		//v.setMarca("TOYOTA");
		//v.setModelo("YARIS");
		
		//System.out.println("Anio: " + v.getAnio());
		//System.out.println("Marca: " + v.getMarca());
		//System.out.println("Modelo: " + v.getModelo());
	
			
		System.out.println("=====Vehiculo 2 Creado=====");
		
		Vehiculo v1 = new Vehiculo("KIA", "SPORTGE","2025", 31000 );

		System.out.println("Marca: " + v1.getMarca());
		System.out.println("Modelo: " + v1.getModelo());
		System.out.println("Anio: " + v1.getAnio());
		System.out.println("Anio: " + v1.getValor());
				
		/*v1.setAnio("2026");
		v1.setMarca("KIA");
		v1.setModelo("CERATO");
		
		System.out.println("Anio: " + v.getAnio());
		System.out.println("Marca: " + v.getMarca());
		System.out.println("Modelo: " + v.getModelo());*/
		
	
		System.out.println("=======Vehiculo 3 Creado=======");
		
		Vehiculo v2 = new Vehiculo("HYNDAY", "TUCSON","2026", 35000 );

		System.out.println("Marca: " + v.getMarca());
		System.out.println("Modelo: " + v.getModelo());
		System.out.println("Anio: " + v.getAnio());
		System.out.println("Anio: " + v.getValor());
		
		/*Vehiculo v2 = new Vehiculo();
		
		v2.setAnio("2027");
		v2.setMarca("HYNDAY");
		v2.setModelo("TUCSON");

		System.out.println("Anio: " + v.getAnio());
		System.out.println("Marca: " + v.getMarca());
		System.out.println("Modelo: " + v.getModelo());*/
		
	}

}
