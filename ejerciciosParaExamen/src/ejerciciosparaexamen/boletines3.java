package ejerciciosparaexamen;

import java.util.Scanner;
import java.util.Random;

/**
 * BOLETÍN CONDICIONALES AVANZADOS - EJERCICIOS COMPLEJOS
 * 
 * Ejercicios clave para examen:
 * 1. Número capicúa (importante)
 * 2. Operador ternario (obligatorio en exámenes)
 * 3. Letra DNI (común en exámenes)
 * 4. Juego de la suma (aleatorios + if)
 */
public class boletines3 {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\n=== CONDICIONALES AVANZADOS ===");
            System.out.println("1. Número capicúa (0-9999)");
            System.out.println("2. Valor absoluto con ternario");
            System.out.println("3. Letra del DNI");
            System.out.println("4. Juego de la suma (aleatorio)");
            System.out.println("5. Precio billete tren");
            System.out.println("6. Días del mes (año bisiesto)");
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
     * Ejercicio 1: Número capicúa (MUY IMPORTANTE PARA EXAMEN)
     * PRUEBAS:
     * Entrada: 1221 → Esperado: "Es capicúa"
     * Entrada: 1234 → Esperado: "No es capicúa"
     * Entrada: 5 → Esperado: "Es capicúa"
     */
    private static void ejercicio1(Scanner scanner) {
        System.out.print("Introduce número (0-9999): ");
        int numero = scanner.nextInt();
        
        if (numero < 0 || numero > 9999) {
            System.out.println("Número fuera de rango");
            return;
        }
        
        boolean esCapicua;
        
        if (numero < 10) {
            // 0-9 siempre son capicúa
            esCapicua = true;
        } else if (numero < 100) {
            // 10-99: comparar decenas y unidades
            esCapicua = (numero / 10 == numero % 10);
        } else if (numero < 1000) {
            // 100-999: comparar centenas con unidades
            esCapicua = (numero / 100 == numero % 10);
        } else {
            // 1000-9999: comparar unidades de millar con unidades, y centenas con decenas
            int millar = numero / 1000;
            int centena = (numero / 100) % 10;
            int decena = (numero / 10) % 10;
            int unidad = numero % 10;
            esCapicua = (millar == unidad && centena == decena);
        }
        
        if (esCapicua) {
            System.out.println(numero + " ES CAPICÚA");
        } else {
            System.out.println(numero + " NO es capicúa");
        }
    }
    
    /**
     * Ejercicio 2: Valor absoluto con ternario (OBLIGATORIO EN EXAMEN)
     * PRUEBAS:
     * Entrada: -5 → Esperado: 5
     * Entrada: 3 → Esperado: 3
     * Entrada: 0 → Esperado: 0
     */
    private static void ejercicio2(Scanner scanner) {
        System.out.print("Introduce un número: ");
        int numero = scanner.nextInt();
        
        // OPERADOR TERNARIO
        int valorAbsoluto = (numero >= 0) ? numero : -numero;
        
        System.out.println("Valor absoluto de " + numero + " = " + valorAbsoluto);
    }
    
    /**
     * Ejercicio 3: Letra del DNI (MUY COMÚN EN EXÁMENES)
     * PRUEBAS:
     * Entrada: 12345678 → Esperado: 'Z' (12345678 % 23 = 14 → Z)
     * Entrada: 00000000 → Esperado: 'T' (0 % 23 = 0 → T)
     * Entrada: 11111111 → Esperado: 'H' (11111111 % 23 = 18 → H)
     */
    private static void ejercicio3(Scanner scanner) {
        System.out.print("Introduce número DNI (8 cifras): ");
        int dni = scanner.nextInt();
        
        if (dni < 0 || dni > 99999999) {
            System.out.println("DNI no válido");
            return;
        }
        
        int resto = dni % 23;
        
        char letra = switch(resto) {
            case 0 -> 'T';
            case 1 -> 'R';
            case 2 -> 'W';
            case 3 -> 'A';
            case 4 -> 'G';
            case 5 -> 'M';
            case 6 -> 'Y';
            case 7 -> 'F';
            case 8 -> 'P';
            case 9 -> 'D';
            case 10 -> 'X';
            case 11 -> 'B';
            case 12 -> 'N';
            case 13 -> 'J';
            case 14 -> 'Z';
            case 15 -> 'S';
            case 16 -> 'Q';
            case 17 -> 'V';
            case 18 -> 'H';
            case 19 -> 'L';
            case 20 -> 'C';
            case 21 -> 'K';
            case 22 -> 'E';
            default -> '?';
        };
        
        System.out.println("DNI " + dni + " -> Letra: " + letra);
        System.out.println("DNI completo: " + dni + letra);
    }
    
    /**
     * Ejercicio 4: Juego de la suma (aleatorios + if)
     * PRUEBAS: Depende de números aleatorios
     */
    private static void ejercicio4(Scanner scanner) {
        Random random = new Random();
        
        // Generar dos números aleatorios entre 1 y 99
        int num1 = random.nextInt(99) + 1;
        int num2 = random.nextInt(99) + 1;
        int sumaCorrecta = num1 + num2;
        
        System.out.println("\n=== JUEGO DE LA SUMA ===");
        System.out.println(num1 + " + " + num2 + " = ?");
        System.out.print("Tu respuesta: ");
        
        int respuesta = scanner.nextInt();
        
        if (respuesta == sumaCorrecta) {
            System.out.println("¡CORRECTO! " + num1 + " + " + num2 + " = " + sumaCorrecta);
        } else {
            System.out.println("INCORRECTO. La respuesta era: " + sumaCorrecta);
        }
    }
    
    /**
     * Ejercicio 5: Precio billete tren (condicionales múltiples)
     * PRUEBAS:
     * Entrada: 1000 km, 10 días → Esperado: 1750€ (30% descuento)
     * Entrada: 500 km, 5 días → Esperado: 1250€ (sin descuento)
     * Entrada: 900 km, 7 días → Esperado: 2250€ (sin descuento)
     */
    private static void ejercicio5(Scanner scanner) {
        final double PRECIO_KM = 2.5;
        
        System.out.print("Distancia a recorrer (km): ");
        double distancia = scanner.nextDouble();
        
        System.out.print("Días de estancia: ");
        int dias = scanner.nextInt();
        
        double precio = distancia * PRECIO_KM;
        
        // Aplicar descuento del 30% si >800km y >7 días
        if (distancia > 800 && dias > 7) {
            precio = precio * 0.7; // 30% descuento
            System.out.println("¡Se aplica descuento del 30%!");
        }
        
        System.out.printf("Precio del billete: %.2f€\n", precio);
    }
    
    /**
     * Ejercicio 6: Días del mes (año bisiesto) - COMPLEJO
     * PRUEBAS:
     * Entrada: mes=2, año=2024 → Esperado: 29 días (bisiesto)
     * Entrada: mes=2, año=2023 → Esperado: 28 días
     * Entrada: mes=4, año=2024 → Esperado: 30 días
     */
    private static void ejercicio6(Scanner scanner) {
        System.out.print("Número de mes (1-12): ");
        int mes = scanner.nextInt();
        
        System.out.print("Año: ");
        int año = scanner.nextInt();
        
        if (mes < 1 || mes > 12) {
            System.out.println("Mes no válido");
            return;
        }
        
        int dias;
        switch(mes) {
            case 1, 3, 5, 7, 8, 10, 12 -> dias = 31;
            case 4, 6, 9, 11 -> dias = 30;
            case 2 -> {
                // Febrero: verificar si es bisiesto
                boolean esBisiesto = (año % 4 == 0 && año % 100 != 0) || (año % 400 == 0);
                dias = esBisiesto ? 29 : 28;
            }
            default -> dias = 0;
        }
        
        System.out.println("El mes " + mes + " del año " + año + " tiene " + dias + " días");
    }
}