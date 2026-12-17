import java.util.Random;

public class PerezCarlos_T06_05 {
    public static void main(String[] args){
        final int ROW = 4;
        final int COLUMNS = 4;
        
        Random rand = new Random();

        // Creamos las matrices A y B
        int[][] matrixA;
        int[][] matrixB;
        matrixA = new int[ROW][COLUMNS];
        matrixB = new int[ROW][COLUMNS];

        // Boolean para despues comparar
        boolean mayor;

        // Rellenamos la matriz A con numeros randoms de 1 a 100
        System.out.println("Matrix A:");
        for (int i = 0; i < ROW; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                matrixA[i][j] = rand.nextInt(100) + 1;
                System.out.printf("%4d", matrixA[i][j]);
            }
            System.out.println();
        }

        // Rellenamos la matriz B con numeros randoms de 1 a 100
        System.out.println("Matrix B:");
        for (int i = 0; i < ROW; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                matrixB[i][j] = rand.nextInt(100) + 1;
                System.out.printf("%4d", matrixB[i][j]);
            }
            System.out.println();
        }

        // Bucle para comparar cada numero, en el caso de que la matriz b tenga un numero mas grande que la matriz A el boolean pasa a false
        mayor = true;
        for (int i = 0; i < ROW; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                if (matrixA[i][j] <= matrixB[i][j]) {
                    mayor = false;
                }
            }
        }

        // Segun la boolean se muestra uno o otro
        System.out.println(mayor ? "A es mayor que B" : "A no es mayor que B");
    }
}