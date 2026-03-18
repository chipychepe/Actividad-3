package Actividad_3;


public class main {
	
	    
	    public static void main(String[] args) {
	    	
	    	Persona Persona1 = new Persona ("Marcelo", "Rojas", 18, 49789435, false);
	    	Persona1.mostrarDatos();
	    	
	    	System.out.println("-----------------------------");
	    	
	    	
	    	Persona Persona2 = new Persona();
			
	    	 System.out.println("Nombre: " + Persona2.getNombre());
	    	 Persona2.setNombre("Benjamin");
	    	 Persona2.setApellidos ("Berrios");
	    	 Persona2.setEdad(18);
	    	 Persona2.setNumeroDocumentoIdentidad (49260996);
	    	 Persona2.setCasado (false);
	    	
	    	
	    	 
            		 
            	 Persona Persona3 = new Persona();
				
		    	 System.out.println("Nombre: " + Persona3.getNombre());
		    	 Persona3.setNombre("Jefferson");
		    	 Persona3.setApellidos ("Mallon");
		    	 Persona3.setEdad(20);
		    	 Persona3.setNumeroDocumentoIdentidad (47345654);
		    	 Persona3.setCasado (true);
	    	 
	    	
 
	    
	     }}