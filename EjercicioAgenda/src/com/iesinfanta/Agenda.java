package com.iesinfanta;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Scanner;

public class Agenda {
	
	private ArrayList<Persona> personas;

	public Agenda() {
		super();
	}

	public Agenda(ArrayList<Persona> personas) {
		super();
		this.personas = personas;
	}

	public ArrayList<Persona> getPersonas() {
		return personas;
	}

	public void setPersonas(ArrayList<Persona> personas) {
		this.personas = personas;
	}

	@Override
	public String toString() {
		return "Agenda [personas=" + personas + "]";
	}
	
	
	public void annadirPersona(Persona p){ 
		
		personas.add(p);
		System.out.println("Persona "+p+" añadida");
		
	}
	
	public void borrarPersona(String dni) {
		boolean borrada=false;
		
		
		Iterator <Persona> it= personas.iterator();
		
		while(it.hasNext()) {
			Persona persona= it.next();
			if(persona.getDni().equals(dni)) {
				it.remove();
				borrada=true;
			}
		}
		if(borrada==false) {
			System.out.println("No se han encontrado coincidencias");
		}else {
			System.out.println("Persona borrada correctamente");
		}
		
	}
	
	public void buscarPersona(String dni) {
		boolean buscada=false;
		
		
		for (Persona persona : personas) {
			if(persona.getDni().equals(dni)) {
				System.out.println(persona);
				buscada=true;
			}
		}
		if(buscada==false) {
			System.out.println("No se han encontrado coincidencias");
		}
		
	}
	
	public void mostrarLista() {
		for (Persona persona : personas) {
			System.out.println(persona);
		}
	}
	
	

}
