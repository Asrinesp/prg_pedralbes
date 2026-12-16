import java.util.Random;
import java.util.Scanner;

public class PerezCarlos_T06_02 {
    public static void main(String[] args){
        // Creamos constantes para el tamao del arrayList
        final int ROW = 10;
        final int COLUMNS = 10;
        // Declaramos el arrayList
        int[][] matrix;

        // Ponemos el tamaño que queremos al arrayList
        matrix = new int[ROW][COLUMNS];

        // Declaramos variables int que usaremos
        int fila, columna;

        // String del usuario para saber si quiere continuar
        String strUsr;

        // Cramos las variables para el scanner y el random
        Random rand = new Random();
        Scanner input = new Scanner(System.in);

        // Boolean para el bucle
        boolean salir;

        // Inicializar todos los elementos en 0
        for (int i = 0; i < ROW; i++)
            for (int j = 0; j < COLUMNS; j++)
                matrix[i][j] = 0;

        // Ponemos 20 numeros random en el arrayList en posiciones randoms
        for (int i = 0; i < 20; i++) {
            do {
                fila = rand.nextInt(ROW);
                columna = rand.nextInt(COLUMNS);
            } while (matrix[fila][columna] != 0);

            matrix[fila][columna] = rand.nextInt(99) + 1;
        }

        // Inicializamos la boolean en false para el bucle
        salir = false;
        // Bucle que sale al momento que la boolean "salir" este en true
        while (!salir) {
            // Preguntamos al usuario que fila quiera observar con un rango del 1 al 10
            System.out.println("Introduce un numero entre 1 - 10 para seleccionar la fila");
            do {
                fila = input.nextInt() - 1;
            } while (fila < 0 || fila >= ROW);

            // Preguntamos al usuario que columna quiera observar con un rango del 1 al 10
            System.out.println("Introduce un numero entre 1 - 10 para seleccionar la columna");
            do {
                columna = input.nextInt() - 1;
            } while (columna < 0 || columna >= COLUMNS);

            // Le printamos el resultado
            System.out.printf("El numero que has pedido es el siguiente: %d\n", matrix[fila][columna]);

            // Preguntamos si quiere continuar o no
            System.out.println("Quieres continuar? S/N");
            input.nextLine();
            strUsr = input.nextLine();

            // Comprobamos la respuesta, si es un no o una n salimos, cualquier otra cosa se sigue
            strUsr = strUsr.toUpperCase();
            if (strUsr.equals("N") || strUsr.equals("NO")) {
                salir = true;
            }
        }
    }
}