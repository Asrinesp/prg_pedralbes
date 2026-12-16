import java.util.Random;

public class PerezCarlos_T06_01 {
    public static void main(String[] args){
        // Creamos constantes para el tamao del arrayList
        final int ROW = 5;
        final int COLUMNS = 5;
        // Declaramos el arrayList
        int[][] matrix;

        // Ponemos el tamaño que queremos al arrayList
        matrix = new int[ROW][COLUMNS];

        // Declaramos variables int que usaremos
        int fila, columna;

        // Cramos las variables para el random
        Random rand = new Random();

        // Inicializar todos los elementos en 0
        for (int i = 0; i < ROW; i++)
            for (int j = 0; j < COLUMNS; j++)
                matrix[i][j] = 0;

        // Mostramos toda el arrayList
        System.out.println("Matrix en 0:");
        for (int i = 0; i < ROW; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }

        // En dos posiciones aleatorias ponemos numeros aleatorios
        for (int i = 0; i < 2; i++) {
            do {
                fila = rand.nextInt(ROW);
                columna = rand.nextInt(COLUMNS);
            } while (matrix[fila][columna] != 0);

            matrix[fila][columna] = rand.nextInt(99) + 1;
            System.out.printf("Valor %d introducido en la posicion [%d][%d]\n", matrix[fila][columna], fila + 1, columna + 1);
        }

        // Volvemos a motrar el arrayList con los numeros puestos
        System.out.println("Matrix con dos numeros randoms:");
        for (int i = 0; i < ROW; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }
    }
}