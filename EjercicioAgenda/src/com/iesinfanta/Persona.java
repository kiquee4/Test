package com.iesinfanta;

public class Persona {
	
	/*primer comentario para commitear*/ 
	
	private String dni; 
	private String nombre; 
	private String apellido; 
	private int num_telefono;
	public Persona() {
		super();
	}
	public Persona(String dni, String nombre, String apellido, int num_telefono) {
		super();
		this.dni = dni;
		this.nombre = nombre;
		this.apellido = apellido;
		this.num_telefono = num_telefono;
	}
	public String getDni() {
		return dni;
	}
	public void setDni(String dni) {
		this.dni = dni;
	}
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		this.nombre = nombre;
	}
	public String getApellido() {
		return apellido;
	}
	public void setApellido(String apellido) {
		this.apellido = apellido;
	}
	public int getNum_telefono() {
		return num_telefono;
	}
	public void setNum_telefono(int num_telefono) {
		this.num_telefono = num_telefono;
	}
	@Override
	public String toString() {
		return "Persona [dni=" + dni + ", nombre=" + nombre + ", apellido=" + apellido + ", num_telefono="
				+ num_telefono + "]";
	} 
	
	

}
