package com.upn.pruebas;

public class Empleado {

	private String codigo;
	private String nombre;
	private String apellido;
	private double salario;
	private int edad;

	private static int contador;

	public Empleado() {
		this.contador++;
	}

	public String getCodigo() {
		return codigo;
	}

	public void setCodigo(String codigo) {

		// si codigo esta vacio o es un espacio en blanco
		if (codigo == null || codigo.trim().length() == 0) {

			this.codigo = String.valueOf(this.contador);
		} else {
			this.codigo = codigo;
		}
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {

		if (nombre == null || nombre.trim().length() == 0) {

			this.nombre = "UNKNOWN";
		} else {
			this.nombre = nombre;
		}

	}

	public String getApellido() {
		return apellido;
	}

	public void setApellido(String apellido) {
		
		if(apellido == null || apellido.trim().length()==0  ) {
		
			this.apellido = "UNKNOWN";
		} else {
			this.apellido = apellido;
		}
		
	}

	public double getsalario() {
		return salario;
	}

	public void setSueldo(double sueldo) {
		
		if(sueldo < 0) {
			this.salario = 0;
		}else {
			this.salario = sueldo;
		}
		
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		
		if(edad >= 0 && edad <= 100) {
			this.edad = edad;
		}else {
			this.edad = 0;
		}
		
		
	}

	// Get para la variable estatica
	public static int getContador() {
		return contador;
	}

	// ToString
	@Override
	public String toString() {
		return "Empleado [codigo=" + codigo + ", nombre=" + nombre + ", apellido=" + apellido + ", sueldo=" + salario
				+ ", edad=" + edad + "]";
	}

}
