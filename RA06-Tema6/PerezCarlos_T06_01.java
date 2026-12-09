import java.util.Random;

public class PerezCarlos_T06_01 {
    public static void main(String[] args){
        final int ROW = 5;
        final int COLUMNS = 5;
        int[][] matrix;

        matrix = new int[ROW][COLUMNS];

        int fila, columna;

        Random rand = new Random();

        for (int i = 0; i < ROW; i++)
            for (int j = 0; j < COLUMNS; j++)
                matrix[i][j] = 0;

        System.out.println("Matrix en 0:");
        for (int i = 0; i < ROW; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }

        for (int i = 0; i < 2; i++) {
            do {
                fila = rand.nextInt(ROW);
                columna = rand.nextInt(COLUMNS);
            } while (matrix[fila][columna] != 0);

            matrix[fila][columna] = rand.nextInt(99) + 1;
            System.out.printf("Valor %d introducido en la posicion [%d][%d]\n", matrix[fila][columna], fila + 1, columna + 1);
        }

        System.out.println("Matrix con dos numeros randoms:");
        for (int i = 0; i < ROW; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                System.out.printf("%4d", matrix[i][j]);
            }
            System.out.println();
        }
    }
}