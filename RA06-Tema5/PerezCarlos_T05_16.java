import java.util.Scanner;

public class PerezCarlos_T05_16 {
    public static void main (String[] args) {
        // Variable para Scanner
        Scanner input = new Scanner(System.in);

        // El string de usuario y la copia
        String strUsr, copia;

        // Variable para guardar caracteres
        char c;

        // Pedimos un Strig al usuario y ponemos copia en vacio
        System.out.println("Escribe una cadena de text: ");
        strUsr = input.nextLine();
        copia = "";

        // Hacemos un for que recorre el String y va comprobando si la letra es mayuscula
        for (int i = 0; i < strUsr.length(); i++) {
            c = strUsr.charAt(i);

            if (c >= 'A' && c <= 'Z') {
                // En el caso de que sea mayuscula al caracter se le suma 32, que en la tabla ASCII es el equivalente para minusculas
                c += 32;
            }
            // Vamos sumando los caracteres a copia para guardar los resultados
            copia += c;
        }

        // Printamos los resultados
        System.out.println("Original: " + strUsr);
        System.out.println("Copia: " + copia);
    }
}