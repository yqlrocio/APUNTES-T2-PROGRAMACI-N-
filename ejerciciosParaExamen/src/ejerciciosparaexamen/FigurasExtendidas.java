package ejerciciosparaexamen;
import java.util.Scanner;

/**
 * OPCIÓN 5 - FIGURAS CON ASTERISCOS (VERSIÓN EXTENDIDA)
 * 
 * EJEMPLOS DE PRUEBA:
 * 
 * Triángulo rectángulo (tamaño 4):
 * *
 * **
 * ***
 * ****
 * 
 * Triángulo invertido (tamaño 4):
 * ****
 * ***
 * **
 * *
 * 
 * Triángulo centrado (tamaño 4):
 *    *
 *   ***
 *  *****
 * *******
 * 
 * Triángulo centrado invertido (tamaño 4):
 * *******
 *  *****
 *   ***
 *    *
 * 
 * Hexágono (tamaño 3):
 *   ***
 *  *****
 * *******
 * *******
 *  *****
 *   ***
 */
public class FigurasExtendidas {
    
    /**
     * Método principal para mostrar el menú de figuras
     */
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int opcion;
        
        do {
            mostrarMenuFiguras();
            opcion = scanner.nextInt();
            
            switch (opcion) {
                case 1 -> dibujarTrianguloRectangulo(scanner);
                case 2 -> dibujarTrianguloInvertido(scanner);
                case 3 -> dibujarTrianguloCentrado(scanner);
                case 4 -> dibujarTrianguloCentradoInvertido(scanner);
                case 5 -> dibujarHexagono(scanner);
                case 0 -> System.out.println("¡Hasta luego!");
                default -> System.out.println("Opción no válida.");
            }
            
            if (opcion != 0) {
                System.out.println("\nPresiona Enter para continuar...");
                scanner.nextLine();
                scanner.nextLine();
            }
            
        } while (opcion != 0);
        
        scanner.close();
    }
    
    /**
     * Muestra el menú de figuras
     */
    private static void mostrarMenuFiguras() {
        System.out.println("\n=== MENÚ DE FIGURAS ===");
        System.out.println("1. Triángulo rectángulo");
        System.out.println("2. Triángulo rectángulo invertido");
        System.out.println("3. Triángulo centrado");
        System.out.println("4. Triángulo centrado invertido");
        System.out.println("5. Hexágono");
        System.out.println("0. Salir");
        System.out.print("Elige una opción: ");
    }
    
    /**
     * 1. Triángulo rectángulo al derecho
     * Ejemplo tamaño 4:
     * *
     * **
     * ***
     * ****
     */
    private static void dibujarTrianguloRectangulo(Scanner scanner) {
        System.out.println("\n=== TRIÁNGULO RECTÁNGULO ===");
        System.out.print("Introduce el tamaño (>=1): ");
        int tamaño = scanner.nextInt();
        
        if (tamaño < 1) {
            System.out.println("Error: el tamaño debe ser mayor o igual a 1.");
            return;
        }
        
        System.out.println("Triángulo rectángulo de tamaño " + tamaño + ":\n");
        
        for (int fila = 1; fila <= tamaño; fila++) {
            for (int columna = 1; columna <= fila; columna++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    /**
     * 2. Triángulo rectángulo al revés
     * Ejemplo tamaño 4:
     * ****
     * ***
     * **
     * *
     */
    private static void dibujarTrianguloInvertido(Scanner scanner) {
        System.out.println("\n=== TRIÁNGULO RECTÁNGULO INVERTIDO ===");
        System.out.print("Introduce el tamaño (>=1): ");
        int tamaño = scanner.nextInt();
        
        if (tamaño < 1) {
            System.out.println("Error: el tamaño debe ser mayor o igual a 1.");
            return;
        }
        
        System.out.println("Triángulo invertido de tamaño " + tamaño + ":\n");
        
        for (int fila = tamaño; fila >= 1; fila--) {
            for (int columna = 1; columna <= fila; columna++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
    /**
     * 3. Triángulo centrado (isósceles)
     * Ejemplo tamaño 4:
     *    *
     *   ***
     *  *****
     * *******
     */
    private static void dibujarTrianguloCentrado(Scanner scanner) {
        System.out.println("\n=== TRIÁNGULO CENTRADO ===");
        System.out.print("Introduce el tamaño (>=1): ");
        int tamaño = scanner.nextInt();
        
        if (tamaño < 1) {
            System.out.println("Error: el tamaño debe ser mayor o igual a 1.");
            return;
        }
        
        System.out.println("Triángulo centrado de tamaño " + tamaño + ":\n");
        
        for (int fila = 1; fila <= tamaño; fila++) {
            // Espacios antes de los asteriscos
            for (int espacio = 1; espacio <= tamaño - fila; espacio++) {
                System.out.print(" ");
            }
            
            // Asteriscos (2*fila-1 para crear el patrón centrado)
            for (int asterisco = 1; asterisco <= 2*fila - 1; asterisco++) {
                System.out.print("*");
            }
            
            System.out.println();
        }
    }
    
    /**
     * 4. Triángulo centrado invertido
     * Ejemplo tamaño 4:
     * *******
     *  *****
     *   ***
     *    *
     */
    private static void dibujarTrianguloCentradoInvertido(Scanner scanner) {
        System.out.println("\n=== TRIÁNGULO CENTRADO INVERTIDO ===");
        System.out.print("Introduce el tamaño (>=1): ");
        int tamaño = scanner.nextInt();
        
        if (tamaño < 1) {
            System.out.println("Error: el tamaño debe ser mayor o igual a 1.");
            return;
        }
        
        System.out.println("Triángulo centrado invertido de tamaño " + tamaño + ":\n");
        
        for (int fila = tamaño; fila >= 1; fila--) {
            // Espacios antes de los asteriscos
            for (int espacio = 1; espacio <= tamaño - fila; espacio++) {
                System.out.print(" ");
            }
            
            // Asteriscos (2*fila-1)
            for (int asterisco = 1; asterisco <= 2*fila - 1; asterisco++) {
                System.out.print("*");
            }
            
            System.out.println();
        }
    }
    
    /**
     * 5. Hexágono regular
     * Ejemplo tamaño 3:
     *   ***
     *  *****
     * *******
     * *******
     *  *****
     *   ***
     */
    private static void dibujarHexagono(Scanner scanner) {
        System.out.println("\n=== HEXÁGONO ===");
        System.out.print("Introduce el tamaño (>=2): ");
        int tamaño = scanner.nextInt();
        
        if (tamaño < 2) {
            System.out.println("Error: el tamaño debe ser mayor o igual a 2.");
            return;
        }
        
        System.out.println("Hexágono de tamaño " + tamaño + ":\n");
        
        // Parte superior del hexágono
        for (int fila = 1; fila <= tamaño; fila++) {
            // Espacios antes de los asteriscos
            for (int espacio = 1; espacio <= tamaño - fila; espacio++) {
                System.out.print(" ");
            }
            
            // Asteriscos (tamaño + 2*(fila-1))
            for (int asterisco = 1; asterisco <= tamaño + 2*(fila-1); asterisco++) {
                System.out.print("*");
            }
            
            System.out.println();
        }
        
        // Parte inferior del hexágono
        for (int fila = tamaño; fila >= 1; fila--) {
            // Espacios antes de los asteriscos
            for (int espacio = 1; espacio <= tamaño - fila; espacio++) {
                System.out.print(" ");
            }
            
            // Asteriscos (tamaño + 2*(fila-1))
            for (int asterisco = 1; asterisco <= tamaño + 2*(fila-1); asterisco++) {
                System.out.print("*");
            }
            
            System.out.println();
        }
    }
}