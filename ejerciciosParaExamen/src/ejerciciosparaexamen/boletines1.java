package ejerciciosparaexamen;

import java.util.Scanner;

/**
 * BOLETÍN IF-ELSE - EJERCICIOS ESENCIALES
 * 
 * Ejercicios clave para examen:
 * 1. Par/Impar
 * 2. Ecuación de segundo grado (más complejo)
 * 3. Piedra, Papel, Tijera
 * 4. Suma de dos números igual al tercero
 */
public class boletines1 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\n=== BOLETÍN IF-ELSE ===");
            System.out.println("1. Par o Impar");
            System.out.println("2. Número casi-cero");
            System.out.println("3. Ecuación de segundo grado");
            System.out.println("4. Contar cifras (0-99999)");
            System.out.println("5. Piedra, Papel, Tijera");
            System.out.println("6. Suma de dos = tercero");
            System.out.println("0. Salir");
            System.out.print("Elige ejercicio: ");
            opcion = scanner.nextInt();
            
            switch(opcion) {
                case 1 -> ejercicio1(scanner);
                case 2 -> ejercicio2(scanner);
                case 3 -> ejercicio3(scanner);
                case 4 -> ejercicio4(scanner);
                case 5 -> ejercicio5(scanner);
                case 6 -> ejercicio6(scanner);
            }
        } while(opcion != 0);
        
        scanner.close();
    }
    
    /**
     * Ejercicio 1: Par o Impar
     * PRUEBAS:
     * Entrada: 4 → Esperado: "Par"
     * Entrada: 7 → Esperado: "Impar"
     */
    private static void ejercicio1(Scanner scanner) {
        System.out.print("Introduce un número entero: ");
        int numero = scanner.nextInt();
        
        if (numero % 2 == 0) {
            System.out.println(numero + " es PAR");
        } else {
            System.out.println(numero + " es IMPAR");
        }
    }
    
    /**
     * Ejercicio 2: Número casi-cero
     * PRUEBAS:
     * Entrada: 0.5 → Esperado: "Es casi-cero"
     * Entrada: 0 → Esperado: "NO es casi-cero"
     * Entrada: 1.2 → Esperado: "NO es casi-cero"
     */
    private static void ejercicio2(Scanner scanner) {
        System.out.print("Introduce un número decimal: ");
        double numero = scanner.nextDouble();
        
        // Número casi-cero: (-1, 0) U (0, 1)
        boolean esCasiCero = (numero > -1 && numero < 0) || (numero > 0 && numero < 1);
        
        if (esCasiCero) {
            System.out.println(numero + " es un número CASI-CERO");
        } else {
            System.out.println(numero + " NO es un número casi-cero");
        }
    }
    
    /**
     * Ejercicio 3: Ecuación de segundo grado (IMPORTANTE PARA EXAMEN)
     * PRUEBAS:
     * Entrada: a=1, b=0, c=-4 → Esperado: x1=2, x2=-2
     * Entrada: a=1, b=2, c=1 → Esperado: x=-1 (solución única)
     * Entrada: a=1, b=1, c=1 → Esperado: "No tiene soluciones reales"
     */
    private static void ejercicio3(Scanner scanner) {
        System.out.println("Ecuación: ax² + bx + c = 0");
        System.out.print("Introduce a: ");
        double a = scanner.nextDouble();
        System.out.print("Introduce b: ");
        double b = scanner.nextDouble();
        System.out.print("Introduce c: ");
        double c = scanner.nextDouble();
        
        if (a == 0) {
            System.out.println("No es una ecuación de segundo grado");
            return;
        }
        
        double discriminante = b * b - 4 * a * c;
        
        if (discriminante > 0) {
            double x1 = (-b + Math.sqrt(discriminante)) / (2 * a);
            double x2 = (-b - Math.sqrt(discriminante)) / (2 * a);
            System.out.printf("Soluciones reales: x1 = %.2f, x2 = %.2f\n", x1, x2);
        } else if (discriminante == 0) {
            double x = -b / (2 * a);
            System.out.printf("Solución única: x = %.2f\n", x);
        } else {
            System.out.println("No tiene soluciones reales");
        }
    }
    
    /**
     * Ejercicio 4: Contar cifras (0-99999)
     * PRUEBAS:
     * Entrada: 5 → Esperado: "1 cifra"
     * Entrada: 42 → Esperado: "2 cifras"
     * Entrada: 1000 → Esperado: "4 cifras"
     */
    private static void ejercicio4(Scanner scanner) {
        System.out.print("Introduce número (0-99999): ");
        int numero = scanner.nextInt();
        
        if (numero < 0 || numero > 99999) {
            System.out.println("Número fuera de rango");
            return;
        }
        
        int cifras;
        if (numero < 10) cifras = 1;
        else if (numero < 100) cifras = 2;
        else if (numero < 1000) cifras = 3;
        else if (numero < 10000) cifras = 4;
        else cifras = 5;
        
        System.out.println("El número tiene " + cifras + " cifra(s)");
    }
    
    /**
     * Ejercicio 5: Piedra, Papel, Tijera (IMPORTANTE PARA EXAMEN)
     * PRUEBAS:
     * Entrada: PIEDRA, TIJERA → Esperado: "Jugador 1 gana"
     * Entrada: PAPEL, PIEDRA → Esperado: "Jugador 1 gana"
     * Entrada: PIEDRA, PIEDRA → Esperado: "Empate"
     */
    private static void ejercicio5(Scanner scanner) {
        scanner.nextLine(); // Limpiar buffer
        
        System.out.print("Jugador 1 (PIEDRA/PAPEL/TIJERA): ");
        String jugador1 = scanner.nextLine().toUpperCase();
        
        System.out.print("Jugador 2 (PIEDRA/PAPEL/TIJERA): ");
        String jugador2 = scanner.nextLine().toUpperCase();
        
        if (!esOpcionValida(jugador1) || !esOpcionValida(jugador2)) {
            System.out.println("Opción no válida");
            return;
        }
        
        if (jugador1.equals(jugador2)) {
            System.out.println("EMPATE");
        } else if (
            (jugador1.equals("PIEDRA") && jugador2.equals("TIJERA")) ||
            (jugador1.equals("PAPEL") && jugador2.equals("PIEDRA")) ||
            (jugador1.equals("TIJERA") && jugador2.equals("PAPEL"))
        ) {
            System.out.println("Gana JUGADOR 1");
        } else {
            System.out.println("Gana JUGADOR 2");
        }
    }
    
    private static boolean esOpcionValida(String opcion) {
        return opcion.equals("PIEDRA") || opcion.equals("PAPEL") || opcion.equals("TIJERA");
    }
    
    /**
     * Ejercicio 6: Suma de dos números igual al tercero
     * PRUEBAS:
     * Entrada: 3, 4, 7 → Esperado: "3 + 4 = 7"
     * Entrada: 5, 2, 3 → Esperado: "5 - 2 = 3" (NO, debería ser 2+3=5)
     * Entrada: 1, 2, 4 → Esperado: "Ninguna combinación"
     */
    private static void ejercicio6(Scanner scanner) {
        System.out.println("Introduce tres números enteros:");
        System.out.print("Número 1: ");
        int a = scanner.nextInt();
        System.out.print("Número 2: ");
        int b = scanner.nextInt();
        System.out.print("Número 3: ");
        int c = scanner.nextInt();
        
        boolean encontrado = false;
        
        if (a + b == c) {
            System.out.println(a + " + " + b + " = " + c);
            encontrado = true;
        }
        if (a + c == b) {
            System.out.println(a + " + " + c + " = " + b);
            encontrado = true;
        }
        if (b + c == a) {
            System.out.println(b + " + " + c + " = " + a);
            encontrado = true;
        }
        
        if (!encontrado) {
            System.out.println("Ninguna combinación suma el tercer número");
        }
    }
}