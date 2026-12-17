import java.util.Scanner;

public class PerezCarlos_T06_04 {
    public static void main(String[] args){
        // Constantes
        final int ROW = 50;
        final int COLUMNS = 50;

        // Creamos una matriz grande
        int[][] matrix;
        matrix = new int[ROW][COLUMNS];

        // Variables int que iremos utilizando
        int sumaFila, sumaColumna, sumaTotal, filaUsr, columnaUsr, numUsr;

        // Variable para el scanner
        Scanner input = new Scanner(System.in);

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

        // Empezamos el salir en false y empezamos el bucke
        salir = false;
        do {
            // MENU
            System.out.printf(
                "======================================\n" +
                "1.- Suma de las filas\n" +
                "2.- Suma de las columnas\n" +
                "3.- Suma total\n" +
                "4.- Mediana\n" +
                "5.- Salir\n" +
                "======================================\n"
            );

            // Preguntamos la opcion al usuario
            numUsr = input.nextInt();

            switch (numUsr) {
                // Hacemos la suma de los numeros por fila
                case 1:
                    for (int i = 0; i < filaUsr; i++) {
                        sumaFila = 0;
                        for (int j = 0; j < columnaUsr; j++) {
                            sumaFila += matrix[i][j];
                        }
                        System.out.printf("Suma de la fila %d: %d\n", i + 1, sumaFila);
                    }
                    break;
                // Hacemos la suma de los numeros por columna
                case 2:
                    for (int i = 0; i < columnaUsr; i++) {
                        sumaColumna = 0;
                        for (int j = 0; j < filaUsr; j++) {
                            sumaColumna += matrix[j][i];
                        }
                        System.out.printf("Suma de la fila %d: %d\n", i + 1, sumaColumna);
                    }
                    break;
                // La suma total de todos los numeros
                case 3:
                    sumaTotal = 0;
                    for (int i = 0; i < filaUsr; i++) {
                        for (int j = 0; j < columnaUsr; j++) {
                            sumaTotal += matrix[i][j];
                        }
                    }
                    System.out.printf("Suma total: %d\n", sumaTotal);
                    break;
                // La media de los numeros
                case 4:
                    // Tenemos que hacer la suma total otra vez por si el usuario selecciona esta opcion antes
                    sumaTotal = 0;
                    for (int i = 0; i < filaUsr; i++) {
                        for (int j = 0; j < columnaUsr; j++) {
                            sumaTotal += matrix[i][j];
                        }
                    }
                    System.out.printf("Media: %.2f\n", (double) sumaTotal / (filaUsr * columnaUsr));
                    break;
                // Salir
                case 5:
                    System.out.println("ADIOS!");
                    salir = true;
                    break;
                // En caso de un numero incorrecto
                default:
                    System.out.println("Introducce un numero valido");
                    break;
            }
        } while (!salir);
    }
}