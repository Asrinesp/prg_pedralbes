public class PerezCarlos_T06_03 {
    public static void main(String[] args){
        final int ROW = 7;
        final int COLUMNS = 24;
        int[][] matrix;

        matrix = new int[ROW][COLUMNS];

        // Inicializar todos los elementos en 0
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

        
    }
}