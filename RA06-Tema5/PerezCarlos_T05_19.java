import java.util.Scanner;

public class PerezCarlos_T05_19 {
    public static void main (String[] args) {
        // Variable para Scanner
        Scanner input = new Scanner(System.in);

        // El string de usuario y la copia
        String strUsr;

        // Variable para guardar caracteres
        char primerC, ultimoC;

        // Boolean que cambia segun si es palabra palindromo o no
        boolean palindromo;

        // Pedimos un Strig al usuario y ponemos copia en vacio
        System.out.println("Escribe una cadena de text: ");
        strUsr = input.nextLine();

        // Lo ponemos en true
        palindromo = true;
        // Hacemos un for que recorre el String
        for (int i = 0; i < strUsr.length() / 2; i++) {
            // Guardamos el caracter actual
            primerC = strUsr.charAt(i);
            // Guardamos el caracter en la misma posicion al reves del actual
            ultimoC = strUsr.charAt(strUsr.length() - 1 - i);
            
            // Comprobamos si el caracter actual y el caracter en la misma posicion desde atras son iguales
            if (primerC != ultimoC) {
                // En el caso de que una sea distinta se pone en false
                palindromo = false;
            }
        }

        // Printamos los resultados
        System.out.println(palindromo ? "Es palindromo" : "No es palindromo");
    }
}