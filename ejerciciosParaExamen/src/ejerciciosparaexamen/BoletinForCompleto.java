package ejerciciosparaexamen;


import java.util.Scanner;

/**
 * BOLETÍN FOR COMPLETO - Ejercicios 1 al 8 (página 7 del PDF)
 * 
 * EJERCICIOS FOR:
 * 1. Contar del 1 al N
 * 2. Múltiplos de 3
 * 3. Media de 10 números
 * 4. Suma primeros 10 impares
 * 5. Factorial
 * 6. 5 calificaciones - ¿Hay suspenso?
 * 7. Número primo
 * 8. Números entre A y B
 */
public class BoletinForCompleto {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\n=== EJERCICIOS FOR (1-8) ===");
            System.out.println("1. Contar del 1 al N");
            System.out.println("2. Contar múltiplos de 3 hasta N");
            System.out.println("3. Media de 10 números");
            System.out.println("4. Suma primeros 10 números impares");
            System.out.println("5. Factorial de un número");
            System.out.println("6. 5 calificaciones - ¿Hay algún suspenso?");
            System.out.println("7. Número primo");
            System.out.println("8. Números entre A y B");
            System.out.println("0. Salir");
            System.out.print("Elige ejercicio (1-8): ");
            
            opcion = scanner.nextInt();
            
            switch(opcion) {
                case 1 -> ejercicio1(scanner);
                case 2 -> ejercicio2(scanner);
                case 3 -> ejercicio3(scanner);
                case 4 -> ejercicio4();
                case 5 -> ejercicio5(scanner);
                case 6 -> ejercicio6(scanner);
                case 7 -> ejercicio7(scanner);
                case 8 -> ejercicio8(scanner);
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción no válida.");
            }
            
        } while(opcion != 0);
        
        scanner.close();
    }
    
    /**
     * EJERCICIO 1: Escribir una aplicación para aprender a contar
     * Pide un número n y muestra todos los números del 1 al n.
     * 
     * PRUEBAS:
     * Entrada: n=5 → Resultado: 1 2 3 4 5
     * Entrada: n=3 → Resultado: 1 2 3
     */
    private static void ejercicio1(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 1: CONTAR DEL 1 AL N ===");
        System.out.print("Introduce un número N: ");
        int n = scanner.nextInt();
        
        if (n < 1) {
            System.out.println("El número debe ser mayor que 0");
            return;
        }
        
        System.out.println("Números del 1 al " + n + ":");
        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println(); // Salto de línea final
    }
    
    /**
     * EJERCICIO 2: Contar múltiplos de 3
     * Cuenta los múltiplos de 3 desde 1 hasta un número N.
     * 
     * PRUEBAS:
     * Entrada: n=10 → Resultado: 3, 6, 9 (3 múltiplos)
     * Entrada: n=20 → Resultado: 3, 6, 9, 12, 15, 18 (6 múltiplos)
     */
    private static void ejercicio2(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 2: MÚLTIPLOS DE 3 ===");
        System.out.print("Introduce un número N: ");
        int n = scanner.nextInt();
        
        int contador = 0;
        System.out.print("Múltiplos de 3 hasta " + n + ": ");
        
        for (int i = 1; i <= n; i++) {
            if (i % 3 == 0) {
                System.out.print(i + " ");
                contador++;
            }
        }
        
        System.out.println("\nTotal de múltiplos de 3: " + contador);
    }
    
    /**
     * EJERCICIO 3: Media de 10 números
     * Pide 10 números y muestra su media.
     * 
     * PRUEBAS:
     * Entrada: 1,2,3,4,5,6,7,8,9,10 → Media = 5.5
     * Entrada: 5,5,5,5,5,5,5,5,5,5 → Media = 5.0
     */
    private static void ejercicio3(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 3: MEDIA DE 10 NÚMEROS ===");
        
        double suma = 0;
        
        System.out.println("Introduce 10 números:");
        for (int i = 1; i <= 10; i++) {
            System.out.print("Número " + i + ": ");
            double numero = scanner.nextDouble();
            suma += numero;
        }
        
        double media = suma / 10;
        System.out.printf("La media de los 10 números es: %.2f\n", media);
    }
    
    /**
     * EJERCICIO 4: Suma de los primeros 10 números impares
     * Calcula la suma de: 1 + 3 + 5 + 7 + 9 + 11 + 13 + 15 + 17 + 19
     * 
     * PRUEBA: Resultado siempre es 100
     */
    private static void ejercicio4() {
        System.out.println("\n=== EJERCICIO 4: SUMA DE 10 PRIMEROS IMPARES ===");
        
        int suma = 0;
        System.out.print("Suma de los 10 primeros números impares: ");
        
        for (int i = 1, contador = 0; contador < 10; i += 2, contador++) {
            suma += i;
            System.out.print(i);
            if (contador < 9) System.out.print(" + ");
        }
        
        System.out.println(" = " + suma);
        System.out.println("Resultado: " + suma);
    }
    
    /**
     * EJERCICIO 5: Factorial de un número (MUY IMPORTANTE)
     * n! = n × (n-1) × (n-2) × ... × 1
     * 0! = 1
     * 
     * PRUEBAS:
     * Entrada: 5 → 5! = 120
     * Entrada: 0 → 0! = 1
     * Entrada: 1 → 1! = 1
     */
    private static void ejercicio5(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 5: FACTORIAL ===");
        System.out.print("Introduce un número: ");
        int n = scanner.nextInt();
        
        if (n < 0) {
            System.out.println("No existe factorial de números negativos");
            return;
        }
        
        long factorial = 1;
        
        // Mostrar la operación
        System.out.print(n + "! = ");
        for (int i = n; i > 0; i--) {
            factorial *= i;
            System.out.print(i);
            if (i > 1) System.out.print(" × ");
        }
        
        System.out.println(" = " + factorial);
    }
    
    /**
     * EJERCICIO 6: 5 calificaciones - ¿Hay algún suspenso?
     * Pide 5 calificaciones y dice si hay algún suspenso (<5).
     * 
     * PRUEBAS:
     * Entrada: 5,6,7,4,8 → Resultado: "Sí hay suspensos" (por el 4)
     * Entrada: 6,7,8,9,5 → Resultado: "No hay suspensos"
     */
    private static void ejercicio6(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 6: ¿HAY ALGÚN SUSPENSO? ===");
        
        boolean haySuspenso = false;
        
        System.out.println("Introduce 5 calificaciones (0-10):");
        for (int i = 1; i <= 5; i++) {
            System.out.print("Calificación " + i + ": ");
            double calificacion = scanner.nextDouble();
            
            if (calificacion < 5) {
                haySuspenso = true;
            }
        }
        
        if (haySuspenso) {
            System.out.println("RESULTADO: SÍ hay al menos un suspenso");
        } else {
            System.out.println("RESULTADO: NO hay suspensos, todo aprobado");
        }
    }
    
    /**
     * EJERCICIO 7: Número primo (MUY IMPORTANTE)
     * Un número primo es mayor que 1 y solo divisible por 1 y por sí mismo.
     * 
     * PRUEBAS:
     * Entrada: 7 → Resultado: "Es primo"
     * Entrada: 4 → Resultado: "No es primo"
     * Entrada: 1 → Resultado: "No es primo"
     */
    private static void ejercicio7(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 7: NÚMERO PRIMO ===");
        System.out.print("Introduce un número: ");
        int n = scanner.nextInt();
        
        if (n <= 1) {
            System.out.println(n + " NO es primo");
            return;
        }
        
        boolean esPrimo = true;
        
        // Solo necesitamos comprobar hasta la raíz cuadrada
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                esPrimo = false;
                break;
            }
        }
        
        if (esPrimo) {
            System.out.println(n + " ES PRIMO");
        } else {
            System.out.println(n + " NO es primo");
        }
        
        // Mostrar divisores para entender mejor
        System.out.print("Divisores de " + n + ": 1");
        for (int i = 2; i <= n; i++) {
            if (n % i == 0) {
                System.out.print(", " + i);
            }
        }
        System.out.println();
    }
    
    /**
     * EJERCICIO 8: Números entre A y B
     * Muestra los números entre A y B, en orden ascendente o descendente.
     * 
     * PRUEBAS:
     * Entrada: A=3, B=7 → Resultado: 3 4 5 6 7
     * Entrada: A=7, B=3 → Resultado: 7 6 5 4 3
     */
    private static void ejercicio8(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 8: NÚMEROS ENTRE A Y B ===");
        System.out.print("Introduce número A: ");
        int a = scanner.nextInt();
        System.out.print("Introduce número B: ");
        int b = scanner.nextInt();
        
        System.out.print("Números entre " + a + " y " + b + ": ");
        
        if (a <= b) {
            // Orden ascendente
            for (int i = a; i <= b; i++) {
                System.out.print(i + " ");
            }
        } else {
            // Orden descendente
            for (int i = a; i >= b; i--) {
                System.out.print(i + " ");
            }
        }
        
        System.out.println(); // Salto de línea final
    }
}