package ejerciciosparaexamen;

import java.util.Scanner;
import java.util.Random;

/**
 * BOLETÍN WHILE y DO-WHILE (Páginas 4-6 del PDF)
 */
public class boletinnn4 {

	public static void main(String[] args) {
		Scanner scanner = new Scanner(System.in);
		int opcion;

		do {
			System.out.println("\n=== BOLETÍN WHILE y DO-WHILE ===");
			System.out.println("=== WHILE ===");
			System.out.println("1. Suma hasta negativo");
			System.out.println("2. Contar positivos");
			System.out.println("3. Media hasta negativo");
			System.out.println("4. Estadísticas 10 números");
			System.out.println("5. Estadísticas edades (IMPORTANTE)");
			System.out.println("6. Árbol más alto");
			System.out.println("\n=== DO-WHILE ===");
			System.out.println("7. Números 1-20");
			System.out.println("8. Números pares 1-200");
			System.out.println("9. Suma 1 hasta N");
			System.out.println("10. Tabla multiplicar");
			System.out.println("11. Adivinar número (ordenador)");
			System.out.println("12. Piedra papel tijera mejorado");
			System.out.println("13. Calculadora con menú (DO-WHILE)");
			System.out.println("14. Dados con validación");
			System.out.println("0. Salir");
			System.out.print("Elige ejercicio: ");

			opcion = scanner.nextInt();

			switch (opcion) {
			case 5 -> ejercicio5EstadisticasEdades(scanner);
			case 6 -> ejercicio6ArbolMasAlto(scanner);
			case 11 -> ejercicio11AdivinarNumero(scanner);
			case 13 -> ejercicio13CalculadoraMenu(scanner);
			}

		} while (opcion != 0);

		scanner.close();
	}

	// ========== WHILE ==========

	/**
	 * Ejercicio 5: Estadísticas edades (MUY IMPORTANTE PARA EXAMEN)
	 */
	private static void ejercicio5EstadisticasEdades(Scanner scanner) {
		System.out.println("\n=== ESTADÍSTICAS DE EDADES ===");

		int edad;
		int totalAlumnos = 0;
		int sumaEdades = 0;
		int mayoresEdad = 0;

		System.out.println("Introduce edades (negativo para terminar):");
		System.out.print("Edad: ");
		edad = scanner.nextInt();

		while (edad >= 0) {
			totalAlumnos++;
			sumaEdades += edad;

			if (edad >= 18) {
				mayoresEdad++;
			}

			System.out.print("Edad: ");
			edad = scanner.nextInt();
		}

		if (totalAlumnos > 0) {
			double media = (double) sumaEdades / totalAlumnos;
			System.out.println("\n=== RESULTADOS ===");
			System.out.println("Total alumnos: " + totalAlumnos);
			System.out.println("Suma edades: " + sumaEdades);
			System.out.printf("Media edades: %.2f\n", media);
			System.out.println("Mayores de edad: " + mayoresEdad);
		} else {
			System.out.println("No se introdujeron edades válidas");
		}
	}

	/**
	 * Ejercicio 6: Árbol más alto (buscar máximo)
	 */
	private static void ejercicio6ArbolMasAlto(Scanner scanner) {
		System.out.println("\n=== ÁRBOL MÁS ALTO ===");

		double altura;
		double alturaMaxima = 0;
		int contador = 0;

		System.out.println("Introduce alturas en metros (ej: 1.20):");
		System.out.println("(-1 para terminar)");

		while (true) {
			System.out.print("Altura árbol " + (contador + 1) + ": ");
			altura = scanner.nextDouble();

			if (altura == -1) {
				break;
			}

			if (altura > alturaMaxima) {
				alturaMaxima = altura;
				System.out.println("¡Nueva altura máxima! (" + altura + " m)");
			}

			contador++;
		}

		if (contador > 0) {
			System.out.println("\n=== RESULTADO ===");
			System.out.printf("Árbol más alto: %.2f metros\n", alturaMaxima);
			System.out.println("Total árboles medidos: " + contador);
		} else {
			System.out.println("No se introdujeron alturas");
		}
	}

	// ========== DO-WHILE ==========

	/**
	 * Ejercicio 11: Adivinar número (ordenador adivina)
	 */
	private static void ejercicio11AdivinarNumero(Scanner scanner) {
		System.out.println("\n=== ADIVINAR NÚMERO ===");
		System.out.println("Piensa un número entre 1 y 100");
		System.out.println("Yo intentaré adivinarlo");
		System.out.println("Responde: 1=mayor, 2=menor, 3=igual");

		Random random = new Random();
		int minimo = 1;
		int maximo = 100;
		int intentos = 0;
		int respuesta;

		do {
			intentos++;
			int propuesta = random.nextInt(maximo - minimo + 1) + minimo;

			System.out.println("\nIntento " + intentos + ": ¿Es el " + propuesta + "?");
			System.out.print("(1=Mi número es MAYOR, 2=Mi número es MENOR, 3=¡ACERTASTE!): ");
			respuesta = scanner.nextInt();

			if (respuesta == 1) {
				minimo = propuesta + 1;
				System.out.println("Entonces tu número es mayor que " + propuesta);
			} else if (respuesta == 2) {
				maximo = propuesta - 1;
				System.out.println("Entonces tu número es menor que " + propuesta);
			} else if (respuesta != 3) {
				System.out.println("Respuesta no válida. Usa 1, 2 o 3.");
				intentos--; // No contar este intento
			}

		} while (respuesta != 3 && minimo <= maximo);
		{

			if (respuesta == 3) {
				System.out.println("\n¡HE ACERTADO! en " + intentos + " intentos");
			} else {
				System.out.println("\n¡Algo ha ido mal! ¿Seguro que seguiste las reglas?");
			}
		}

	}

	/**
	 * Ejercicio 13: Calculadora con menú DO-WHILE
	 */
	private static void ejercicio13CalculadoraMenu(Scanner scanner) {
		System.out.println("\n=== CALCULADORA CON MENÚ ===");

		char opcion;

		do {
			System.out.print("\nIntroduce primer número: ");
			double num1 = scanner.nextDouble();
			System.out.print("Introduce segundo número: ");
			double num2 = scanner.nextDouble();

			System.out.println("\n=== MENÚ CALCULADORA ===");
			System.out.println("A. SUMAR LOS NÚMEROS");
			System.out.println("B. RESTAR LOS NÚMEROS");
			System.out.println("C. MULTIPLICAR LOS NÚMEROS");
			System.out.println("D. DIVIDIR LOS NÚMEROS");
			System.out.println("E. SALIR");
			System.out.print("Elige opción: ");

			opcion = scanner.next().toUpperCase().charAt(0);

			switch (opcion) {
			case 'A' -> System.out.println("Suma: " + (num1 + num2));
			case 'B' -> System.out.print("aaa");
			default -> System.out.println("default");
			}
		} while (true);

	}
}