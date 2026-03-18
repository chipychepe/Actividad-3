package Actividad_3;

public class Persona {
	    String nombre;
	    String apellidos;
	    int edad;
	    int numeroDocumentoIdentidad;
	    boolean casado;
	    
	    // CONSTRUCTOR VACIO
	    public Persona() {
			
		}
	    
	    // CONSTRUCTOR CON PARAMETROS
	    public Persona(String nombre, String apellidos, int edad, int numeroDocumentoIdentidad, boolean casado) {
	        this.nombre = nombre;
	        this.apellidos = apellidos;
	        this.edad = edad; 
	        this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
	        this.casado = casado;
	    }

		public String getNombre() {
			return nombre;
		}

		public void setNombre(String nombre) {
			this.nombre = nombre;
		}

		public String getApellidos() {
			return apellidos;
		}

		public void setApellidos(String apellidos) {
			this.apellidos = apellidos;
		}

		public int getEdad() {
			return edad;
		}

		public void setEdad(int edad) {
			this.edad = edad;
		}
		public int getNumeroDocumentoIdentidad() {
			return numeroDocumentoIdentidad;
		}

		public void setNumeroDocumentoIdentidad(int numeroDocumentoIdentidad) {
			this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
		}

		public boolean isCasado() {
			return casado;
		}

		public void setCasado(boolean casado) {
			this.casado = casado;
		}

		@Override
		public String toString() {
			return "Persona [nombre=" + nombre + ", apellidos=" + apellidos + ", edad=" + edad
					+ ", numeroDocumentoIdentidad=" + numeroDocumentoIdentidad + ", casado=" + casado + "]";
		}
	    
	    public void mostrarDatos() {
			System.out.println(toString());
		}

}
