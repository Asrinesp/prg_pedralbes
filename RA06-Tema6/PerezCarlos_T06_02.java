import java.util.Random;
import java.util.Scanner;

public class PerezCarlos_T06_02 {
    public static void main(String[] args){
        final int ROW = 10;
        final int COLUMNS = 10;
        int[][] matrix;

        matrix = new int[ROW][COLUMNS];

        int fila, columna;

        String strUsr;

        Random rand = new Random();
        Scanner input = new Scanner(System.in);

        boolean salir;

        // Inicializar todos los elementos en 0
        for (int i = 0; i < ROW; i++)
            for (int j = 0; j < COLUMNS; j++)
                matrix[i][j] = 0;

        for (int i = 0; i < 20; i++) {
            do {
                fila = rand.nextInt(ROW);
                columna = rand.nextInt(COLUMNS);
            } while (matrix[fila][columna] != 0);

            matrix[fila][columna] = rand.nextInt(99) + 1;
        }

        salir = false;
        while (!salir) {
            System.out.println("Introduce un numero entre 1 - 10 para seleccionar la fila");
            do {
                fila = input.nextInt() - 1;
            } while (fila < 0 || fila >= ROW);

            System.out.println("Introduce un numero entre 1 - 10 para seleccionar la columna");
            do {
                columna = input.nextInt() - 1;
            } while (columna < 0 || columna >= COLUMNS);

            System.out.printf("El numero que has pedido es el siguiente: %d\n", matrix[fila][columna]);

            System.out.println("Quieres continuar? S/N");
            input.nextLine();
            strUsr = input.nextLine();

            strUsr = strUsr.toUpperCase();
            if (strUsr.equals("N") || strUsr.equals("NO")) {
                salir = true;
            }
        }
    }
}