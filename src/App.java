import java.util.Scanner;
import java.util.InputMismatchException;

public class App {
    public static void main(String[] args) {
        // Arreglo original predefinido según instrucciones
        int[] arrayOriginal = {11, 8, -12, 15, 25, -2, 14, 8}; 
        Scanner scanner = new Scanner(System.in);
        int opcionMetodo = 0;
        int opcionOrden = 0;

        System.out.println("Arreglo Original: ");
        imprimirArreglo(arrayOriginal);

        // Validación de entrada para el método
        while (true) {
            try {
                System.out.println("\nSeleccione el algoritmo de ordenamiento:");
                System.out.println("1. Inserción (Insertion Sort)");
                System.out.println("2. Shell Sort");
                System.out.print("Opción: ");
                opcionMetodo = scanner.nextInt();
                if (opcionMetodo == 1 || opcionMetodo == 2) break;
                System.out.println("Error: Por favor ingrese 1 o 2.");
            } catch (InputMismatchException e) {
                System.out.println("Error: Entrada no válida. Ingrese un número.");
                scanner.next(); // Limpiar el buffer
            }
        }

        // Validación de entrada para el orden
        while (true) {
            try {
                System.out.println("\nSeleccione el tipo de orden:");
                System.out.println("1. Ascendente");
                System.out.println("2. Descendente");
                System.out.print("Opción: ");
                opcionOrden = scanner.nextInt();
                if (opcionOrden == 1 || opcionOrden == 2) break;
                System.out.println("Error: Por favor ingrese 1 o 2.");
            } catch (InputMismatchException e) {
                System.out.println("Error: Entrada no válida. Ingrese un número.");
                scanner.next(); // Limpiar el buffer
            }
        }

        boolean asc = (opcionOrden == 1);
        
        // Se crea una copia para no modificar el arreglo original directamente
        int[] copiaArreglo = arrayOriginal.clone(); 

        if (opcionMetodo == 1) {
            System.out.println("\n--- ORDENAMIENTO POR INSERCIÓN ---");
            CInsertion insercion = new CInsertion();
            insercion.sort(copiaArreglo, asc);
        } else {
            System.out.println("\n--- ORDENAMIENTO POR SHELL ---");
            CShell shell = new CShell();
            shell.sort(copiaArreglo, asc);
        }
        
        scanner.close();
    }

    public static void imprimirArreglo(int[] arr) {
        System.out.print("[ ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println("]");
    }
}