import java.util.Scanner;
import java.util.Random;

public class PerezCarlos_T06_04 {
    public static void main(String[] args){
        final int ROW = 50;
        final int COLUMNS = 50;
        int[][] matrix;

        matrix = new int[ROW][COLUMNS];

        int sumaFila, sumaColumna, sumaTotal, filaUsr, columnaUsr;

        Scanner input = new Scanner(System.in);
        Random rand = new Random();
        
        System.out.println("Cuantas filas quieres? [1 - 50]");
        filaUsr = input.nextInt();
        System.out.println("Cuantas columnas quieres? [1 - 50]");
        columnaUsr = input.nextInt();

        sumaFila = 0;
        for (int i = 0; i < filaUsr; i++) {
            sumaColumna = 0;
            for (int j = 0; j < columnaUsr; j++) {
                sumaColumna += matrix[i][j];
            }
        }
    }
}