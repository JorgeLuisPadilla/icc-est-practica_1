public class CShell {
    
    public void sort(int[] array, boolean asc) {
        int n = array.length;
        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        // La secuencia de Shell original (n/2, n/4, ..., 1)
        for (int gap = n / 2; gap > 0; gap /= 2) {
            for (int i = gap; i < n; i++) {
                int temp = array[i];
                int j;
                iteraciones++;

                System.out.print("Paso " + iteraciones + " | Brecha: " + gap + " | Evaluando " + temp + " -> ");

                for (j = i; j >= gap; j -= gap) {
                    comparaciones++;
                    // Lógica combinada para ascendente y descendente
                    boolean condicion = asc ? (array[j - gap] > temp) : (array[j - gap] < temp);

                    if (condicion) {
                        array[j] = array[j - gap];
                        cambios++;
                    } else {
                        break;
                    }
                }
                array[j] = temp;
                if (j != i) cambios++;

                imprimirArreglo(array);
            }
        }

        System.out.println("\n=== RESULTADOS FINALES ===");
        System.out.print("Arreglo ordenado: ");
        imprimirArreglo(array);
        System.out.println("Comparaciones = " + comparaciones);
        System.out.println("Intercambios (Cambios) = " + cambios);
        System.out.println("Pasadas (Iteraciones) = " + iteraciones);
    }

    private void imprimirArreglo(int[] arr) {
        System.out.print("[ ");
        for (int num : arr) {
            System.out.print(num + " ");
        }
        System.out.println("]");
    }
}