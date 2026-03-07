package ejercicios;

import java.util.Scanner;

public class Ejercicio {

	static Scanner entrada= new Scanner(System.in);
	public static void main(String[] args) {
		
		int opcion=0;
		
		System.out.println("1.SUMA");
		System.out.println("2.FACTORIAL");
		
		opcion=entrada.nextInt();
		
		

		
		switch (opcion) {
		
		case 1:
			numsuma();
		break;
		
		case 2:
			factorial();
		break;
		
		default: System.out.print("ERROR");
		
		
		
		
		
		
		
		
		
		
		}
		
		
		
		
		
		
		
		
		
		
		
		
	}

	
	
	static void numsuma() {
		
		int n1, n2, suma;
		
		System.out.print("INGRESE UN NUMERO :");
		n1=entrada.nextInt();
		
		System.out.print("INGRESE UN NUMERO :");
		n2=entrada.nextInt();
		
		
		suma=n1+n2;
		
		System.out.print("EL TOTAL ES :"+suma);
		
	}
	
	
	static void factorial() {
		
		int numfac;
		
		System.out.print("ESCRIBA UN NUMERO :");
		numfac=entrada.nextInt();
		
		 long factorial = 1; // Se usa long para evitar desbordamiento

	        for(int i = 1; i <= numfac; ++i) {
	            factorial *= i; // Multiplicación acumulada
	        }
	  }
	
	
	
	
	
	
	
	
	
	
	
	
}
