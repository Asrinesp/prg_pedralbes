import java.util.Random;

public class PerezCarlos_T06_06 {
    public static void main(String[] args){
        final int ROW = 8;
        final int COLUMNS = 10;
        
        // Matriz donde estaran las respuestas de los alumnos
        char[][] matrix = new char[ROW][COLUMNS];
        
        // Vector donde guardaremos los resultados
        double[] resultados;

        // Vector de soluciones
        char[] soluciones = {'A', 'B', 'C', 'D', 'A', 'C', 'B', 'D', 'A', 'C'};

        // ponemos de tamaño al vector de resultados la cantidad de alumnos (filas)
        resultados = new double[ROW];

        // Variable para random
        Random rand = new Random();

        // Double para los resultados
        double marca;

        // For que pone las respuestas de los alumnos de manera aleatoria
        for (int i = 0; i < ROW; i++)
            for (int j = 0; j < COLUMNS; j++) {
                // Esto funciona de manera que al char A se le suma un numero aleatorio entre 0 y 4, haciendo que asi sea aleatorio la respuesta
                matrix[i][j] = (char) ('A' + rand.nextInt(5));
                // Como E no es una posible respuesta hacemos que sea la respuesta en blanco y lo cambiamos
                if (matrix[i][j] == 'E')
                    matrix[i][j] = '-';
            }

        // Printamos las respuestas de los alumnos
        for (int i = 0; i < ROW; i++) {
            System.out.printf("Alumno %d: ", i + 1);
            for (int j = 0; j < COLUMNS; j++) {
                System.out.printf("%3c", matrix[i][j]);
            }
            System.out.println();
        }
        
        // For para calcular las notas
        for (int i = 0; i < ROW; i++) {
            // Reiniciamos en cada fila la nota
            marca = 0;
            for (int j = 0; j < COLUMNS; j++) {
                // Si la respuesta es igual al resultado se resta uno y si no esta vacia y no es igual se resta 1/3
                if (matrix[i][j] == soluciones[j]){
                    marca++;
                } else if (matrix[i][j] != '-') {
                    marca -= 1.0 / 3;
                }
            }
            // Si la marca es negativa la ponemos en 0
            if (marca < 0)
                marca = 0;
            resultados[i] = marca;
        }

        // Printamos todos los resultados de los alumnos
        System.out.println("Notas de los alumnos:");
        for (int i = 0; i < ROW; i++) {
            System.out.printf("Alumno %d: %.2f\n", (i + 1), resultados[i]);
        }
    }
}