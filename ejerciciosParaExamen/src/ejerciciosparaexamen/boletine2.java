package ejerciciosparaexamen;

import java.util.Scanner;

/**
 * BOLETÍN SWITCH - EJERCICIOS ESENCIALES
 * 
 * Ejercicios clave para examen:
 * 1. Clasificar nota (muy común en exámenes)
 * 2. Calculadora con menú (importante)
 * 3. Dados con palabras (switch complejo)
 */
public class boletine2 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\n=== BOLETÍN SWITCH ===");
            System.out.println("1. Clasificar nota (0-10)");
            System.out.println("2. Día de la semana (1-7)");
            System.out.println("3. Calculadora básica");
            System.out.println("4. Sumar dados (cadena a número)");
            System.out.println("0. Salir");
            System.out.print("Elige ejercicio: ");
            opcion = scanner.nextInt();
            
            switch(opcion) {
                case 1 -> ejercicio1(scanner);
                case 2 -> ejercicio2(scanner);
                case 3 -> ejercicio3(scanner);
                case 4 -> ejercicio4(scanner);
            }
        } while(opcion != 0);
        
        scanner.close();
    }
    
    /**
     * Ejercicio 1: Clasificar nota (MUY IMPORTANTE PARA EXAMEN)
     * PRUEBAS:
     * Entrada: 4 → Esperado: "Insuficiente"
     * Entrada: 6 → Esperado: "Bien"
     * Entrada: 9 → Esperado: "Sobresaliente"
     */
    private static void ejercicio1(Scanner scanner) {
        System.out.print("Introduce nota (0-10): ");
        int nota = scanner.nextInt();
        
        if (nota < 0 || nota > 10) {
            System.out.println("Nota fuera de rango");
            return;
        }
        
        String clasificacion;
        switch(nota) {
            case 0, 1, 2, 3, 4 -> clasificacion = "INSUFICIENTE";
            case 5 -> clasificacion = "SUFICIENTE";
            case 6 -> clasificacion = "BIEN";
            case 7, 8 -> clasificacion = "NOTABLE";
            case 9, 10 -> clasificacion = "SOBRESALIENTE";
            default -> clasificacion = "ERROR";
        }
        
        System.out.println("Nota " + nota + ": " + clasificacion);
    }
    
    /**
     * Ejercicio 2: Día de la semana
     * PRUEBAS:
     * Entrada: 1 → Esperado: "Lunes"
     * Entrada: 6 → Esperado: "Sábado"
     * Entrada: 8 → Esperado: "Error"
     */
    private static void ejercicio2(Scanner scanner) {
        System.out.print("Introduce día (1-7): ");
        int dia = scanner.nextInt();
        
        if (dia < 1 || dia > 7) {
            System.out.println("Día fuera de rango");
            return;
        }
        
        String nombreDia;
        switch(dia) {
            case 1 -> nombreDia = "LUNES";
            case 2 -> nombreDia = "MARTES";
            case 3 -> nombreDia = "MIÉRCOLES";
            case 4 -> nombreDia = "JUEVES";
            case 5 -> nombreDia = "VIERNES";
            case 6 -> nombreDia = "SÁBADO";
            case 7 -> nombreDia = "DOMINGO";
            default -> nombreDia = "ERROR";
        }
        
        System.out.println("Día " + dia + ": " + nombreDia);
    }
    
    /**
     * Ejercicio 3: Calculadora (IMPORTANTE PARA EXAMEN)
     * PRUEBAS:
     * Entrada: 10, 5, 'A' → Esperado: 15
     * Entrada: 10, 5, 'D' → Esperado: 2
     * Entrada: 10, 0, 'D' → Esperado: "Error división por 0"
     */
    private static void ejercicio3(Scanner scanner) {
        System.out.print("Introduce primer número: ");
        double num1 = scanner.nextDouble();
        System.out.print("Introduce segundo número: ");
        double num2 = scanner.nextDouble();
        
        scanner.nextLine(); // Limpiar buffer
        System.out.println("\nA. SUMAR LOS NÚMEROS");
        System.out.println("B. RESTAR LOS NÚMEROS");
        System.out.println("C. MULTIPLICAR LOS NÚMEROS");
        System.out.println("D. DIVIDIR LOS NÚMEROS");
        System.out.print("Elige opción: ");
        
        char opcionCalc = scanner.nextLine().toUpperCase().charAt(0);
        
        switch(opcionCalc) {
            case 'A' -> System.out.println("Suma: " + (num1 + num2));
            case 'B' -> System.out.println("Resta: " + (num1 - num2));
            case 'C' -> System.out.println("Multiplicación: " + (num1 * num2));
            case 'D' -> {
                if (num2 != 0) {
                    System.out.println("División: " + (num1 / num2));
                } else {
                    System.out.println("Error: división por cero");
                }
            }
            default -> System.out.println("Opción no válida");
        }
    }
    
    /**
     * Ejercicio 4: Sumar dados (cadena a número) - COMPLEJO
     * PRUEBAS:
     * Entrada: "UNO", "DOS" → Esperado: 3
     * Entrada: "CINCO", "SEIS" → Esperado: 11
     * Entrada: "TRES", "CUATRO" → Esperado: 7
     */
    private static void ejercicio4(Scanner scanner) {
        scanner.nextLine(); // Limpiar buffer
        
        System.out.print("Primera tirada (UNO, DOS... SEIS): ");
        String tirada1 = scanner.nextLine().toUpperCase();
        
        System.out.print("Segunda tirada (UNO, DOS... SEIS): ");
        String tirada2 = scanner.nextLine().toUpperCase();
        
        int valor1 = convertirTirada(tirada1);
        int valor2 = convertirTirada(tirada2);
        
        if (valor1 == -1 || valor2 == -1) {
            System.out.println("Tirada no válida");
            return;
        }
        
        System.out.println("Suma: " + (valor1 + valor2));
    }
    
    private static int convertirTirada(String tirada) {
        return switch(tirada) {
            case "UNO" -> 1;
            case "DOS" -> 2;
            case "TRES" -> 3;
            case "CUATRO" -> 4;
            case "CINCO" -> 5;
            case "SEIS" -> 6;
            default -> -1;
        };
    }
}