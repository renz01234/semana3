package com.upn.pruebas;

import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

public class Main {

	public static void main(String[] args) {
		
		Scanner teclado = new Scanner(System.in);
		List<Empleado> lista = new ArrayList<>();
		int cant;
		Empleado mayor = new Empleado();
		Empleado menor = new Empleado();
		
		System.out.print("Ingresar cant. empleados: ");
		cant = teclado.nextInt();
		teclado.nextLine();
		
		//Bucle para ingreso de datos
		for(int i =1; i<=cant; i++  ) {
			System.out.println("Empleado "+i);
			Empleado e = new Empleado();
			
			System.out.print("* Codigo: ");
			String codigo = teclado.nextLine();
			e.setCodigo(codigo);
			
			System.out.print("* Nombre: ");
			String nombre = teclado.nextLine();
			e.setNombre(nombre);

			System.out.print("* Apellido: ");
			String apellido = teclado.nextLine();
			e.setApellido(apellido);
			
			System.out.print("* Sueldo: ");
			double sueldo = teclado.nextDouble();
			teclado.nextLine();
			e.setSueldo(sueldo);

			System.out.print("* Edad: ");
			int edad = teclado.nextInt();
			teclado.nextLine();		
			e.setEdad(edad);
			
			lista.add(e);
		}
		
		//bucle para encontrar el mayor y menor sueldo del empleado
		for(int i = 0; i<lista.size() ; i++) {
			
			if(i==0) {
				mayor = lista.get(i);
				menor = lista.get(i);
			}else {
				if(lista.get(i).getsalario() > mayor.getsalario()) {
					mayor = lista.get(i);
				}
				if(lista.get(i).getsalario() < menor.getsalario()) {
					menor = lista.get(i);
				}				
			}
		}
		
		System.out.println("--- Reporte de empleados ---");
		int cont = 1;
		for( Empleado e  : lista) {
			System.out.println("Empleado "+cont);
			//System.out.println(e.toString());
			System.out.println("* Codigo: "+e.getCodigo());
			System.out.println("* Nombre: "+e.getNombre());
			System.out.println("* Apellido: "+e.getApellido());
			System.out.println("* Sueldo: "+e.getsalario());
			System.out.println("* Edad: "+e.getEdad());
			cont++;
		}
		
		
		System.out.println("El mayor es");
		System.out.println("* nombre: "+mayor.getNombre());
		System.out.println("* sueldo: "+mayor.getsalario());
		
		System.out.println("El menor es");
		System.out.println("* nombre: "+menor.getNombre());
		System.out.println("* sueldo: "+menor.getsalario());
		
	}

}
