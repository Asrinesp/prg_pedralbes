import java.util.Random;

public class PerezCarlos_T06_03 {
    public static void main(String[] args){
        final int ROW = 7;
        final int COLUMNS = 24;
        int[][] matrix;

        // Ponemos el tamaño que queremos al arrayList
        matrix = new int[ROW][COLUMNS];

        // Declaramos el Random
        Random rand = new Random();

        // Variables int que utilizaremos
        int maxSemana, minSemana, maxDia, minDia, sumaDia, sumaSemana, dias20;

        // Doubles para las medias
        double mediaDia, mediaSemana;

        // Le ponemos temperaturas randoms entre 15 - 35
        for (int i = 0; i < ROW; i++) {
            for (int j = 0; j < COLUMNS; j++) {
                matrix[i][j] = rand.nextInt(21) + 15;
            }
        }

        // Inicializamos los ints
        maxSemana = matrix[0][0];
        minSemana = matrix[0][0];
        sumaSemana = 0;
        dias20 = 0;

        // Empezamos el for principal pasando por todos los dias
        for (int i = 0; i < ROW; i++) {
            // ponemos el max y min dia en el primero numero
            maxDia = matrix[i][0];
            minDia = matrix[i][0];
            // reiniciamos contador de dias para la media
            sumaDia = 0;

            // for para las horas del dia
            for (int j = 0; j < COLUMNS; j++) {
                // Guardamos la temperatura mas alta del dia
                if (matrix[i][j] > maxDia) {
                    maxDia = matrix[i][j];
                }
                // Guardamos la temperatura mas baja del dia
                if (matrix[i][j] < minDia) {
                    minDia = matrix[i][j];
                }
                // Sumamos cada hora para la media
                sumaDia += matrix[i][j];
            }
            // calculamos la media y la mostramos
            mediaDia = (double) sumaDia / COLUMNS;

            System.out.printf("Dia %d -> Max temp: %d / Min temp: %d / Media %.2f\n",
                i + 1, maxDia, minDia, mediaDia
            );

            // Guardamos la temperatura mas alta del dia
            if (maxDia > maxSemana)
                maxSemana = maxDia;

            // Guardamos la temperatura mas baja del dia
            if (minDia < minSemana)
                minSemana = minDia;

            // Sumamos toda la suma de los dias para la media de la semana
            sumaSemana += sumaDia;

            // Contador por si la media supera el 20
            if (mediaDia > 20) {
                dias20++;
            }
        }

        // Hacemos la media de la semana
        mediaSemana = (double) sumaSemana / (ROW * COLUMNS);
        // Printamos todos los resultados
        System.out.printf("Max temp semana -> %d\n", maxSemana);
        System.out.printf("Min temp semana -> %d\n", minSemana);
        System.out.printf("Media semana -> %.2f\n", mediaSemana);
        System.out.printf("Dias con media superior a 20 -> %d\n", dias20);
    }
}