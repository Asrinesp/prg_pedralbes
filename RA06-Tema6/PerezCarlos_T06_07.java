import java.util.Scanner;

public class PerezCarlos_T06_07 {
    public static void main(String[] args){
        // Constantes
        final int ROW = 50;
        final int COLUMNS = 50;

        // Creamos una matriz grande
        int[][] matrix;
        matrix = new int[ROW][COLUMNS];

        // Variables int que iremos utilizando
        int filaUsr, columnaUsr;

        // Variable para el scanner
        Scanner input = new Scanner(System.in);

        // Boolean para saber si la matriz es creciente o no
        boolean creciente;

        // Boolean para el bucle
        boolean salir;
        
        // Preuntamos al usuario por las columnas y filas que quiere con un rango de 1 al 50
        System.out.printf("Cuantas filas quieres? [1 - %d]\n", ROW);
        do {
            filaUsr = input.nextInt();
        } while (filaUsr < 1 || filaUsr > 50);
        System.out.printf("Cuantas columnas quieres? [1 - %d]\n", COLUMNS);
        do {
            columnaUsr = input.nextInt();
        } while (columnaUsr < 1 || columnaUsr > 50);

        // Le pedimos al usuario los numeros que quiere en la matriz
        for (int i = 0; i < filaUsr; i++) {
            for (int j = 0; j < columnaUsr; j++) {
                System.out.printf("Valor fila %d, columna %d: ", i + 1, j + 1);
                matrix[i][j] = input.nextInt();
            }
        }

        // Mostramos la matriz
        for (int i = 0; i < filaUsr; i++) {
            for (int j = 0; j < columnaUsr; j++) {
                System.out.printf("%d ", matrix[i][j]);
            }
            System.out.println();
        }

        // Comprobamos si la matriz es creciente o no
        creciente = true;
        for (int i = 0; i < filaUsr; i++) {
            for (int j = 0; j < columnaUsr; j++) {
                // Comprobamos que no sea la ultima posicion, y si no comprobamos si el numero de la posicion actual es mayor que el de la siguiente posicion, si lo es, cambiamos el boolean a false
                if (j < columnaUsr - 1 && matrix[i][j] > matrix[i][j + 1]) {
                    creciente = false;
                }
                // Comprobamos que no sea la ultima posicion, y si no comprobamos si el numero de la posicion actual es mayor que el de la siguiente posicion, si lo es, cambiamos el boolean a false
                if (i < filaUsr - 1 && matrix[i][j] > matrix[i + 1][j]) {
                    creciente = false;
                }
            }
        }

        System.out.printf(creciente ? "La matriz es creciente\n" : "La matriz no es creciente\n");
    }
}