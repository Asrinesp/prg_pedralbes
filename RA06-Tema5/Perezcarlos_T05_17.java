import java.util.Scanner;

public class Perezcarlos_T05_17 {
    public static void main (String[] args) {
        // Variable para Scanner
        Scanner input = new Scanner(System.in);

        // El string de usuario y la vocales
        String strUsr, vocales, consonantes;

        // Variable para guardar caracteres
        char c;

        // Pedimos un Strig al usuario y ponemos vocales en vacio
        System.out.println("Escribe una cadena de text: ");
        strUsr = input.nextLine();

        vocales = "";
        consonantes = "";

        // Hacemos un for que recorre el String, se transforma el caracter en masyucula para ahorrar comprobaciones y se mira si la letra es vocal se guarda en un String, si no va a consonante
        for (int i = 0; i < strUsr.length(); i++) {
            c = strUsr.charAt(i);

            if (c >= 'A' && c <= 'Z') {
                // En el caso de que sea mayuscula al caracter se le suma 32, que en la tabla ASCII es el equivalente para minusculas
                c += 32;
            }

            if (c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u') 
                vocales += c;
            else
                consonantes += c;

        }

        // Forma de hacerlo con indexOf
        /*
        for (int i = 0; i < strUsr.length(); i++) {
            c = strUsr.charAt(i);

            if ("aeiouAEIOU".indexOf(c) != -1) 
                vocales += c;
            else
                consonantes += c;

        }
        */

        // Printamos los resultados
        System.out.println("Original: " + strUsr);
        System.out.println("vocales: " + vocales);
        System.out.println("Consonantes: " + consonantes);
    }
}