package com.iesinfanta;
import java.util.Scanner;
import java.util.ArrayList;

public class Principal {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		//comentario para generar conflicto
		//comentario para rama
		Scanner teclado= new Scanner(System.in);
		Persona p= new Persona("56023475T", "Enrique", "Diaz", 777443829); 
		Persona p2= new Persona(); 
		Persona p3= new Persona();
		
		ArrayList<Persona> personas = new ArrayList<Persona>(); 
		Agenda agenda= new Agenda(personas);  
		
		personas.add(p); 
		int menu; 
		
		do {
			System.out.println("Digame que quiere hacer: ");
			System.out.println("1: añadir persona");
			System.out.println("2: borrar persona");
			System.out.println("3: buscar persona");
			System.out.println("4: mostrar la agenda");
			
			int eleccion = teclado.nextInt(); 
			teclado.nextLine();
			
			switch(eleccion) {
			case 1: 
				Persona nueva = new Persona();
				System.out.println("Digame el dni de la persona a añadir");
				nueva.setDni(teclado.nextLine());
				
				System.out.println("Digame el nombre");
				nueva.setNombre(teclado.nextLine());
				
				System.out.println("Digame el apellido");
				nueva.setApellido(teclado.nextLine());
				
				System.out.println("Digame el telefono");
				nueva.setNum_telefono(teclado.nextInt());
				teclado.nextLine();
				
				agenda.annadirPersona(nueva); 
				break;
				
			case 2: 
				System.out.println("Diagame el dni de la persona que quiere eliminar");
				String dniElim=teclado.nextLine();
				 
				if(dniElim.length()!=9) {
					System.out.println("Dni no valido, pruebe de nuevo");
					dniElim=teclado.nextLine();
					
				}
				
				agenda.borrarPersona(dniElim);
				break; 
				
			case 3: 
				System.out.println("Dime el dni de la persona que quieres buscar");
				String dniBusc=teclado.nextLine();
				if(dniBusc.length()!=9) {
					System.out.println("Dni no valido, pruebe de nuevo");
					dniBusc=teclado.nextLine();
				}
				agenda.buscarPersona(dniBusc);
				break; 
				
			case 4: 
				agenda.mostrarLista();
				break; 
			}
			System.out.println("Quieres seguir en el menu?");
			System.out.println("1= si, 2= no");
			menu=teclado.nextInt();
		}while(menu!=2); 
		System.out.println("Has salido del menu");

	}

}
