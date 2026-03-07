package ejercicios;

import java.util.Scanner;

public class Ejercicios {

	 static Scanner entrada = new Scanner(System.in);
	 static int opcion, num;

	public static void main(String[] args) {
		
		

        do {

            System.out.println("\n.......... MENU PRINCIPAL ..........");
            System.out.println("1. CICLOS Y OPERACIONES NUMERICAS");
            System.out.println("2. CONDICIONES Y DIVISIBILIDAD");
            System.out.println("3. USO DE SWITCH");
            System.out.println("4. ANALISIS NUMERICO");
            System.out.println("5. PATRONES Y TRANSFORMACIONES");
            System.out.println("0. SALIR");
            System.out.print("SELECCIONE UNA OPCION: ");

            opcion = leerEntero();

            switch (opcion) {

                case 1:
                    ciclosyOperaciones();
                    break;

                case 2:
                    CondicionesyDivisibilidad();
                    break;

                case 3:
                    switchs();
                    break;

                case 4:
                    AnalisisNumerico();
                    break;

                case 5:
                    PatronesyTransformaciones();
                    break;

                case 0:
                    System.out.println("Programa finalizado.");
                    break;

                default:
                    System.out.println("Opcion invalida");

            }

        } while (opcion != 0);

    
	
		

	} // termina el main.
	
	
	
	

	
	
	//-------------------------------------------------------------------------------
	
	

	// VALIDACION
	
	static int leerEntero() {        
		while(true) { 
        try { 
        	
            return Integer.parseInt(entrada.nextLine());            
            } catch(NumberFormatException e) { 
            System.out.print("Ingrese un número válido: "); 
        } 
    } 
} 

	
	
      static double leerDouble() {    
    	  while(true) { 
        try { 
            return Double.parseDouble(entrada.nextLine());          
            } catch(NumberFormatException e) { 
            System.out.print("Ingrese un número válido: "); 
        } 
    } 
} 


	



    // CICLOS Y OPERACIONES

    static void ciclosyOperaciones() {

        int op;

        do {

            System.out.println("\n... CICLOS Y OPERACIONES ...");
            System.out.println("1. Suma multiplos de 4");
            System.out.println("2. Factorial");
            System.out.println("3. Contar positivos, negativos y ceros");
            System.out.println("4. Promedio pares");
            System.out.println("5. Suma de digitos");
            System.out.println("0. Volver");
            System.out.print("INGRESE UNA OPCION :");

            op = leerEntero();

            switch (op) {

                case 1:
                    suma2num();
                    break;

                case 2:
                    factorial();
                    break;

                case 3:
                    cantidad();
                    break;

                case 4:
                    promedio();
                    break;

                case 5:
                    digitos();
                    break;

            }

        } while (op != 0);

    }

    static void suma2num() {

        int suma = 0;

        System.out.print("Ingrese un numero: ");
        num = entrada.nextInt();

        for (int i = 1; i <= num; i++) {

            if (i % 4 == 0) {
                suma += i;
            }

        }

        System.out.println("La suma es: " + suma);

    }

    static void factorial() {

        System.out.print("Ingrese numero: ");
        num = entrada.nextInt();

        long factorial = 1;

        for (int i = 1; i <= num; i++) {
            factorial *= i;
        }

        System.out.println("Factorial: " + factorial);

    }

    static void cantidad() {

        int positivos = 0, negativos = 0, ceros = 0;

        System.out.print("Cantidad de numeros: ");
        int n = entrada.nextInt();

        for (int i = 1; i <= n; i++) {

            System.out.print("Numero: ");
            int valor = entrada.nextInt();

            if (valor > 0)
                positivos++;
            else if (valor < 0)
                negativos++;
            else
                ceros++;

        }

        System.out.println("Positivos: " + positivos);
        System.out.println("Negativos: " + negativos);
        System.out.println("Ceros: " + ceros);

    }

    static void promedio() {

        int suma = 0, contador = 0;

        System.out.print("Ingrese limite: ");
        num = entrada.nextInt();

        for (int i = 1; i <= num; i++) {

            if (i % 2 == 0) {
                suma += i;
                contador++;
            }

        }

        double promedio = (double) suma / contador;

        System.out.println("Promedio: " + promedio);

    }

    static void digitos() {

        System.out.print("Ingrese numero: ");
        num = entrada.nextInt();

        int suma = 0;

        while (num > 0) {

            suma += num % 10;
            num = num / 10;

        }

        System.out.println("Suma de digitos: " + suma);

    }

    // ------------------------------------
    // CONDICIONES
    // ------------------------------------

    static void CondicionesyDivisibilidad() {

        int op;

        do {

            System.out.println("\n... CONDICIONES ...");
            System.out.println("1. Multiplo de 7 o 11");
            System.out.println("2. Numeros divisibles entre 3 y no entre 2");
            System.out.println("3. Formato de hora");
            System.out.println("0. Volver");
            System.out.print("INGRESE UNA OPCION :");

            op = leerEntero();

            switch (op) {

                case 1:
                    multiplo();
                    break;

                case 2:
                    numdivisibles();
                    break;

                case 3:
                    horaformat();
                    break;

            }

        } while (op != 0);

    }

    static void multiplo() {

        System.out.print("Ingrese numero: ");
        num = entrada.nextInt();

        if (num % 7 == 0 || num % 11 == 0)
            System.out.println("Es multiplo de 7 o 11");
        else
            System.out.println("No es multiplo");

    }

    static void numdivisibles() {

        System.out.print("Ingrese numero: ");
        num = entrada.nextInt();

        for (int i = 1; i <= num; i++) {

            if (i % 3 == 0 && i % 2 != 0)
                System.out.print(i + " ");

        }

    }

    static void horaformat() {

        System.out.print("Ingrese hora: ");
        int hora = entrada.nextInt();

        if (hora < 12)
            System.out.println("Mañana");
        else if (hora < 18)
            System.out.println("Tarde");
        else
            System.out.println("Noche");

    }

    
    // SWITCH
  

    static void switchs() {

        int op;

        do {

            System.out.println("\n--- SWITCH ---");
            System.out.println("1. Numero Romano");
            System.out.println("2. Calculadora");
            System.out.println("0. Volver");

           op = leerEntero();

            switch (op) {

                case 1:
                    numromano();
                    break;

                case 2:
                    calculadora();
                    break;

            }

        } while (op != 0);

    }

    static void numromano() {

        System.out.print("Ingrese numero (1-5): ");
        int n = entrada.nextInt();

        switch (n) {

            case 1:
                System.out.println("I");
                break;
            case 2:
                System.out.println("II");
                break;
            case 3:
                System.out.println("III");
                break;
            case 4:
                System.out.println("IV");
                break;
            case 5:
                System.out.println("V");
                break;
            default:
                System.out.println("Numero invalido");

        }

    }

    static void calculadora() {

        System.out.println("1. SUMAR");
        System.out.println("2. RESTAR");
        System.out.println("3. MULTIPLICAR");

        int op = entrada.nextInt();

        System.out.print("Primer numero: ");
        int a = entrada.nextInt();

        System.out.print("Segundo numero: ");
        int b = entrada.nextInt();

        switch (op) {

            case 1:
                System.out.println("Resultado: " + (a + b));
                break;

            case 2:
                System.out.println("Resultado: " + (a - b));
                break;

            case 3:
                System.out.println("Resultado: " + (a * b));
                break;

        }

    }


    // ANALISIS NUMERICO

    static void AnalisisNumerico() {

        int op;

        do {

            System.out.println("\n... ANALISIS NUMERICO ...");
            System.out.println("1. Mayor y menor");
            System.out.println("2. Tabla division");
            System.out.println("3. Digitos pares");
            System.out.println("4. Numero triangular");
            System.out.println("5. Promedio negativos");
            System.out.println("0. Volver");
            System.out.print("INGRESE UNA OPCION :");

            op = leerEntero();

            switch (op) {

                case 1:
                    mayorymenor();
                    break;

                case 2:
                    tabladiv();
                    break;

                case 3:
                    digitospares();
                    break;

                case 4:
                    triangular();
                    break;

                case 5:
                    promedionumnegati();
                    break;

            }

        } while (op != 0);

    }

    static void mayorymenor() {

        System.out.print("Primer numero: ");
        int a = entrada.nextInt();

        System.out.print("Segundo numero: ");
        int b = entrada.nextInt();

        int mayor = Math.max(a, b);
        int menor = Math.min(a, b);
        int diferencia = Math.abs(a - b);

        System.out.println("Mayor: " + mayor);
        System.out.println("Menor: " + menor);
        System.out.println("Diferencia: " + diferencia);

    }

    static void tabladiv() {

        System.out.print("Ingrese numero: ");
        num = entrada.nextInt();

        for (int i = 1; i <= 10; i++) {

            System.out.println(num + " / " + i + " = " + (num / (double) i));

        }

    }

    static void digitospares() {

        System.out.print("Ingrese numero: ");
        num = entrada.nextInt();

        int contador = 0;

        while (num > 0) {

            int digito = num % 10;

            if (digito % 2 == 0)
                contador++;

            num = num / 10;

        }

        System.out.println("Digitos pares: " + contador);

    }

    static void triangular() {

        System.out.print("Ingrese numero: ");
        num = entrada.nextInt();

        int suma = 0;
        int k = 1;

        while (suma < num) {

            suma += k;
            k++;

        }

        if (suma == num)
            System.out.println("Es triangular");
        else
            System.out.println("No es triangular");

    }

    static void promedionumnegati() {

        int suma = 0, contador = 0;

        System.out.print("Cantidad de numeros: ");
        int n = entrada.nextInt();

        for (int i = 1; i <= n; i++) {

            int valor = entrada.nextInt();

            if (valor < 0) {
                suma += valor;
                contador++;
            }

        }

        if (contador == 0)
            System.out.println("No hay negativos");
        else
            System.out.println("Promedio: " + (double) suma / contador);

    }

    
 
    // PATRONES Y TRANSFORMACIONES

    static void PatronesyTransformaciones() {

        int op;

        do {

            System.out.println("\n--- PATRONES ---");
            System.out.println("1. Primeros multiplos");
            System.out.println("2. Potencias de 2");
            System.out.println("3. Numero invertido");
            System.out.println("4. Determinar suma");
            System.out.println("5. Temperatura");
            System.out.println("0. Volver");
            System.out.print("INGRESE UNA OPCION :");

            op = leerEntero();

            switch (op) {

                case 1:
                    primerosmultip();
                    break;

                case 2:
                    potencias();
                    break;

                case 3:
                    numinvertido();
                    break;

                case 4:
                    determianrsuma();
                    break;

                case 5:
                    temperatura();
                    break;

            }

        } while (op != 0);

    }

    static void primerosmultip() {

        System.out.print("Ingrese numero: ");
        num = entrada.nextInt();

        for (int i = 1; i <= num; i++) {

            System.out.println(6 * i);

        }

    }

    static void potencias() {

        System.out.print("Ingrese numero: ");
        num = entrada.nextInt();

        while (num % 2 == 0) {
            num = num / 2;
        }

        if (num == 1)
            System.out.println("Es potencia de 2");
        else
            System.out.println("No es potencia");

    }

    static void numinvertido() {

        System.out.print("Ingrese numero: ");
        num = entrada.nextInt();

        int invertido = 0;

        while (num > 0) {

            int digito = num % 10;

            invertido = invertido * 10 + digito;

            num = num / 10;

        }

        System.out.println("Numero invertido: " + invertido);

    }

    static void determianrsuma() {

        System.out.print("Ingrese numero: ");
        num = entrada.nextInt();

        int suma = num * (num + 1) / 2;

        if (suma % 2 == 0)
            System.out.println("Es par");
        else
            System.out.println("Es impar");

    }

    static void temperatura() {

        System.out.print("Ingrese temperatura en Celsius: ");
        double c = entrada.nextDouble();

        double f = (c * 9 / 5) + 32;

        System.out.println("Fahrenheit: " + f);

    }

}