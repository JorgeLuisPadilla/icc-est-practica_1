public class CInsertion {
    
    public void sort(int[] array, boolean asc) {
        int n = array.length;
        int comparaciones = 0;
        int cambios = 0;
        int iteraciones = 0;

        for (int i = 1; i < n; ++i) {
            int key = array[i];
            int j = i - 1;
            iteraciones++;

            System.out.print("Paso " + iteraciones + " | Insertando el " + key + " -> ");

            while (j >= 0) {
                comparaciones++;
                // Lógica combinada para ascendente y descendente
                boolean condicion = asc ? (array[j] > key) : (array[j] < key);

                if (condicion) {
                    array[j + 1] = array[j];
                    cambios++;
                    j = j - 1;
                } else {
                    break;
                }
            }
            array[j + 1] = key;
            if (j + 1 != i) cambios++; // Contamos la inserción final como un cambio

            imprimirArreglo(array);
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