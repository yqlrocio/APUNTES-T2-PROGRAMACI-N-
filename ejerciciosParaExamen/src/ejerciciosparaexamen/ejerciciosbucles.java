package ejerciciosparaexamen;

import java.util.Scanner;

/**
 * BOLETÍN BUCLES COMPLETO - Ejercicios 1 al 10 (páginas 8-9 del PDF)
 * 
 * EJERCICIOS BUCLES COMPLEJOS:
 * 1. Incrementar hora
 * 2. Contar primos hasta N
 * 3. Máximo Común Divisor (MCD)
 * 4. Mínimo Común Múltiplo (MCM)
 * 5. Números repetidos por valor
 * 6. Triángulo de asteriscos
 * 7. Pirámide de números
 * 8. Números mayores al anterior
 * 9. Contar dígitos
 * 10. Número capicúa (con bucles)
 */
public class ejerciciosbucles {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        do {
            System.out.println("\n=== EJERCICIOS BUCLES (1-10) ===");
            System.out.println("1. Incrementar hora");
            System.out.println("2. Contar primos hasta N");
            System.out.println("3. Máximo Común Divisor (MCD)");
            System.out.println("4. Mínimo Común Múltiplo (MCM)");
            System.out.println("5. Números repetidos por valor");
            System.out.println("6. Triángulo de asteriscos");
            System.out.println("7. Pirámide de números");
            System.out.println("8. Números mayores al anterior");
            System.out.println("9. Contar dígitos de un número");
            System.out.println("10. Número capicúa (con bucles)");
            System.out.println("0. Salir");
            System.out.print("Elige ejercicio (1-10): ");
            
            opcion = scanner.nextInt();
            
            switch(opcion) {
                case 1 -> ejercicio1(scanner);
                case 2 -> ejercicio2(scanner);
                case 3 -> ejercicio3(scanner);
                case 4 -> ejercicio4(scanner);
                case 5 -> ejercicio5(scanner);
                case 6 -> ejercicio6(scanner);
                case 7 -> ejercicio7(scanner);
                case 8 -> ejercicio8(scanner);
                case 9 -> ejercicio9(scanner);
                case 10 -> ejercicio10(scanner);
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción no válida.");
            }
            
        } while(opcion != 0);
        
        scanner.close();
    }
    
    /**
     * EJERCICIO 1: Incrementar hora
     * Pide hora, minutos, segundos y segundos a incrementar.
     * 
     * PRUEBA:
     * Entrada: hora=13, minutos=59, segundos=51, incremento=10
     * Resultado: 14:00:01
     */
    private static void ejercicio1(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 1: INCREMENTAR HORA ===");
        
        // Leer datos iniciales
        System.out.print("Introduce la hora (0-23): ");
        int hora = scanner.nextInt();
        
        System.out.print("Introduce los minutos (0-59): ");
        int minutos = scanner.nextInt();
        
        System.out.print("Introduce los segundos (0-59): ");
        int segundos = scanner.nextInt();
        
        System.out.print("Segundos a incrementar: ");
        int incremento = scanner.nextInt();
        
        // Validar datos
        if (hora < 0 || hora > 23 || minutos < 0 || minutos > 59 || segundos < 0 || segundos > 59) {
            System.out.println("Hora no válida");
            return;
        }
        
        // Mostrar hora original
        System.out.printf("\nHora original: %02d:%02d:%02d\n", hora, minutos, segundos);
        
        // Añadir segundos
        segundos += incremento;
        
        // Ajustar minutos si segundos >= 60
        if (segundos >= 60) {
            minutos += segundos / 60;  // Añadir minutos completos
            segundos = segundos % 60;   // Quedarse con segundos restantes
        }
        
        // Ajustar horas si minutos >= 60
        if (minutos >= 60) {
            hora += minutos / 60;      // Añadir horas completas
            minutos = minutos % 60;     // Quedarse con minutos restantes
        }
        
        // Ajustar hora si >= 24
        if (hora >= 24) {
            hora = hora % 24;
        }
        
        // Mostrar resultado
        System.out.printf("Hora después de %d segundos: %02d:%02d:%02d\n", 
                         incremento, hora, minutos, segundos);
    }
    
    /**
     * EJERCICIO 2: Contar primos hasta N
     * 
     * PRUEBAS:
     * Entrada: N=10 → Resultado: 4 primos (2,3,5,7)
     * Entrada: N=20 → Resultado: 8 primos
     */
    private static void ejercicio2(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 2: CONTAR PRIMOS HASTA N ===");
        System.out.print("Introduce un número N: ");
        int n = scanner.nextInt();
        
        if (n < 2) {
            System.out.println("No hay números primos menores que " + n);
            return;
        }
        
        int contadorPrimos = 0;
        System.out.print("Números primos hasta " + n + ": ");
        
        for (int i = 2; i <= n; i++) {
            boolean esPrimo = true;
            
            // Comprobar si i es primo
            for (int j = 2; j <= Math.sqrt(i); j++) {
                if (i % j == 0) {
                    esPrimo = false;
                    break;
                }
            }
            
            if (esPrimo) {
                System.out.print(i + " ");
                contadorPrimos++;
            }
        }
        
        System.out.println("\nTotal de números primos: " + contadorPrimos);
    }
    
    /**
     * EJERCICIO 3: Máximo Común Divisor (MCD)
     * Algoritmo ineficiente: buscar desde el menor hacia abajo.
     * 
     * PRUEBAS:
     * Entrada: a=54, b=24 → MCD = 6
     * Entrada: a=101, b=103 → MCD = 1
     */
    private static void ejercicio3(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 3: MÁXIMO COMÚN DIVISOR ===");
        System.out.print("Introduce primer número: ");
        int a = Math.abs(scanner.nextInt());
        
        System.out.print("Introduce segundo número: ");
        int b = Math.abs(scanner.nextInt());
        
        // Encontrar el menor
        int menor = Math.min(a, b);
        int mcd = 1;
        
        // Buscar desde el menor hacia abajo
        for (int i = menor; i >= 1; i--) {
            if (a % i == 0 && b % i == 0) {
                mcd = i;
                break;
            }
        }
        
        System.out.println("MCD(" + a + ", " + b + ") = " + mcd);
    }
    
    /**
     * EJERCICIO 4: Mínimo Común Múltiplo (MCM)
     * Buscar desde el mayor hacia arriba.
     * 
     * PRUEBAS:
     * Entrada: a=4, b=6 → MCM = 12
     * Entrada: a=5, b=7 → MCM = 35
     */
    private static void ejercicio4(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 4: MÍNIMO COMÚN MÚLTIPLO ===");
        System.out.print("Introduce primer número: ");
        int a = scanner.nextInt();
        
        System.out.print("Introduce segundo número: ");
        int b = scanner.nextInt();
        
        // Encontrar el mayor
        int mayor = Math.max(a, b);
        int mcm = mayor;
        
        // Buscar desde el mayor hacia arriba
        while (true) {
            if (mcm % a == 0 && mcm % b == 0) {
                break;
            }
            mcm++;
        }
        
        System.out.println("MCM(" + a + ", " + b + ") = " + mcm);
    }
    
    /**
     * EJERCICIO 5: Números repetidos por valor
     * Ejemplo para N=5:
     * 1
     * 22
     * 333
     * 4444
     * 55555
     * 
     * PRUEBAS:
     * Entrada: N=3 → Resultado: 
     * 1
     * 22
     * 333
     */
    private static void ejercicio5(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 5: NÚMEROS REPETIDOS ===");
        System.out.print("Introduce N (0-20): ");
        int n = scanner.nextInt();
        
        if (n < 0 || n > 20) {
            System.out.println("N debe estar entre 0 y 20");
            return;
        }
        
        System.out.println("Patrón para N=" + n + ":");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i);
            }
            System.out.println();
        }
    }
    
    /**
     * EJERCICIO 6: Triángulo de asteriscos
     * Para N=4:
     * *
     * * *
     * * * *
     * * * * *
     * 
     * PRUEBAS:
     * Entrada: N=3 → 
     * *
     * * *
     * * * *
     */
    private static void ejercicio6(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 6: TRIÁNGULO DE ASTERISCOS ===");
        System.out.print("Introduce N: ");
        int n = scanner.nextInt();
        
        System.out.println("Triángulo de base " + n + ":");
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    
    /**
     * EJERCICIO 7: Pirámide de números
     * Para N=4:
     *    1
     *   121
     *  12321
     * 1234321
     * 
     * PRUEBAS:
     * Entrada: N=3 → 
     *   1
     *  121
     * 12321
     */
    private static void ejercicio7(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 7: PIRÁMIDE DE NÚMEROS ===");
        System.out.print("Introduce N: ");
        int n = scanner.nextInt();
        
        System.out.println("Pirámide de " + n + " filas:");
        
        for (int i = 1; i <= n; i++) {
            // Espacios a la izquierda
            for (int espacio = 1; espacio <= n - i; espacio++) {
                System.out.print(" ");
            }
            
            // Números ascendentes
            for (int j = 1; j <= i; j++) {
                System.out.print(j);
            }
            
            // Números descendentes
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j);
            }
            
            System.out.println();
        }
    }
    
    /**
     * EJERCICIO 8: Números mayores al anterior
     * Solo acepta números > al último introducido.
     * Termina con 0.
     * 
     * PRUEBA EJEMPLO DEL PDF:
     * Dime un número inicial: 20
     * Dime un número: 21 ✓
     * Dime un número: 8 ✗ (Fallo es menor)
     * Dime un número: 15 ✗ (Fallo es menor)
     * Dime un número: 30 ✓
     * Dime un número: 0
     * Total números introducidos: 4
     * Números fallados: 2
     */
    private static void ejercicio8(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 8: NÚMEROS MAYORES AL ANTERIOR ===");
        
        System.out.print("Dime un número inicial: ");
        int numero = scanner.nextInt();
        
        if (numero == 0) {
            System.out.println("No se introdujeron números");
            return;
        }
        
        int ultimo = numero;
        int total = 1;
        int fallos = 0;
        
        while (true) {
            System.out.print("Dime un número: ");
            numero = scanner.nextInt();
            
            if (numero == 0) {
                break;
            }
            
            if (numero > ultimo) {
                System.out.println("  ✓ Aceptado (" + numero + " > " + ultimo + ")");
                ultimo = numero;
                total++;
            } else {
                System.out.println("  ✗ Fallo: " + numero + " no es mayor que " + ultimo);
                fallos++;
            }
        }
        
        System.out.println("\n=== RESULTADOS ===");
        System.out.println("Total de números introducidos: " + total);
        System.out.println("Números fallados: " + fallos);
    }
    
    /**
     * EJERCICIO 9: Contar dígitos de un número
     * El número debe ser > 0.
     * 
     * PRUEBAS:
     * Entrada: 12345 → Resultado: 5 dígitos
     * Entrada: 7 → Resultado: 1 dígito
     */
    private static void ejercicio9(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 9: CONTAR DÍGITOS ===");
        System.out.print("Introduce un número (>0): ");
        int numero = scanner.nextInt();
        
        if (numero <= 0) {
            System.out.println("El número debe ser mayor que 0");
            return;
        }
        
        int contador = 0;
        int temp = numero;
        
        while (temp > 0) {
            temp = temp / 10;
            contador++;
        }
        
        System.out.println("El número " + numero + " tiene " + contador + " dígito(s)");
    }
    
    /**
     * EJERCICIO 10: Número capicúa (con bucles)
     * Usando bucles para comprobar si es capicúa.
     * 
     * PRUEBAS:
     * Entrada: 1221 → Resultado: "Es capicúa"
     * Entrada: 1234 → Resultado: "No es capicúa"
     */
    private static void ejercicio10(Scanner scanner) {
        System.out.println("\n=== EJERCICIO 10: NÚMERO CAPICÚA ===");
        System.out.print("Introduce un número: ");
        int numero = scanner.nextInt();
        
        if (numero < 0) {
            System.out.println("Considerando valor absoluto...");
            numero = Math.abs(numero);
        }
        
        // Convertir a String para manipular dígitos
        String numeroStr = String.valueOf(numero);
        int longitud = numeroStr.length();
        
        boolean esCapicua = true;
        
        // Comparar dígitos de los extremos hacia el centro
        for (int i = 0; i < longitud / 2; i++) {
            char inicio = numeroStr.charAt(i);
            char fin = numeroStr.charAt(longitud - 1 - i);
            
            if (inicio != fin) {
                esCapicua = false;
                break;
            }
        }
        
        if (esCapicua) {
            System.out.println(numero + " ES CAPICÚA");
        } else {
            System.out.println(numero + " NO es capicúa");
        }
        
        // Mostrar comparaciones realizadas
        System.out.println("Comparaciones:");
        for (int i = 0; i < longitud / 2; i++) {
            char inicio = numeroStr.charAt(i);
            char fin = numeroStr.charAt(longitud - 1 - i);
            System.out.println("  Dígito " + (i+1) + " (" + inicio + ") vs " +
                             "dígito " + (longitud - i) + " (" + fin + "): " +
                             (inicio == fin ? "Iguales ✓" : "Diferentes ✗"));
        }
    }
}