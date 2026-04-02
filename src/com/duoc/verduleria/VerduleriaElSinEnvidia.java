/**
 * 
 */
package com.duoc.verduleria;

import java.util.Scanner;


public class VerduleriaElSinEnvidia {


	public static void main(String[] args) {
		
		Scanner scanner = new Scanner(System.in);
		
		//registrarClientes(scanner);
		
		//revisarPromociones(scanner);
		
		//clasificarPesos(scanner);
		
		clasificadorPesosv2(scanner);
		
		System.out.println("=====PROCESO FINALIZADO CORRECTAMENTE=====");
		
		scanner.close();
	}
	
	//TODO implementar menu para seleccionar peso.
	private static void clasificadorPesosv2(Scanner scanner) {
		
		System.out.println("===== CLASIFICADOR DE PRODUCTOS ========");
		
		double totalKilos = 0;
		
		for(int i = 1; i <= 5; i++) {
			
			int opcion = 0;
			
			while(opcion < 1 || opcion > 4) {
				System.out.println("Producto #: " + i);
				System.out.println("Seleccione el peso: ");
				System.out.println("1. 1 kg;");
				System.out.println("2. 2 kg;");
				System.out.println("3. 3 kg;");
				System.out.println("4. 4 kg;");
				System.out.print("Opcion: ");
				opcion = scanner.nextInt();
			}
			
			switch (opcion) {
				case 1:  
					break;
				case 2:
					break;
				case 3:
					break;
				case 4:
					break;
			}
			
			
			
			System.out.print("Peso del producto # " + i + " : ");
			double peso = scanner.nextDouble();
			//totalKilos += peso;
			
			if(peso >= 3 || peso <= 1) {
				System.out.println("Peso extremo");
			}else {
				System.out.println("Peso normal");
				totalKilos += peso;
			}
			
			System.out.println();
		}
		
		System.out.println("Total de kilos acumulados : " + totalKilos);
		System.out.println();	
	}

	private static void registrarClientes(Scanner scanner) {
		System.out.println("===== REGISTRO DE CLIENTES ========");
		String comunaFija = "CENTRO";
		
		for(int i = 1; i <= 3; i++) {
			System.out.println("Cliente # " + i);
			
			System.out.print("Ingresar edad : ");
			int edad = scanner.nextInt();
			scanner.nextLine(); // tecnica milenaria, limpiar buffer
			
			System.out.print("Ingrese Comuna: ");
			String comuna = scanner.nextLine();
			
			if(edad >= 60 && comuna.toUpperCase().equals(comunaFija)) {
				System.out.println("Cliente tiene descuento especial !!!");
			} else {
				System.out.println("Cliente no tiene descuento");
			}
		}
	}

	private static void clasificarPesos(Scanner scanner) {
		System.out.println("===== CLASIFICADOR DE PRODUCTOS ========");
		
		double totalKilos = 0;
		
		for(int i = 1; i <= 5; i++) {
			System.out.print("Peso del producto # " + i + " : ");
			double peso = scanner.nextDouble();
			//totalKilos += peso;
			
			if(peso >= 3 || peso <= 1) {
				System.out.println("Peso extremo");
			}else {
				System.out.println("Peso normal");
				totalKilos += peso;
			}
			
			System.out.println();
		}
		
		System.out.println("Total de kilos acumulados : " + totalKilos);
		System.out.println();
		
	}

	private static void revisarPromociones(Scanner scanner) {
		System.out.println("===== REVISAR COMPRAS ========");
		
		System.out.print("¿Cuantas compras desea registrar ?");
		int cantidadCompras = scanner.nextInt();
		int contador = 1;
		
		while(contador <= cantidadCompras) {
			System.out.println("Compra # " + contador);
			
			System.out.print("Monto Total: ");
			double monto = scanner.nextDouble();
			
			if(monto < 10000 || monto > 20000) {
				System.out.println("Compra fuera de promocion");
			}else {
				System.out.println("Compra dentro de la promo");
			}
			
			contador++;
			System.out.println();
					
		}
	}
}
