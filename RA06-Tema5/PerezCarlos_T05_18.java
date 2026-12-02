import java.util.Scanner;

public class PerezCarlos_T05_18 {
    public static void main (String[] args) {
        // Variable para Scanner
        Scanner input = new Scanner(System.in);

        // El string de usuario y la copia
        String strUsr, palabra;

        int longAct, longMax, inicioAct, inicioMax;
        // Variable para guardar caracteres
        char c;

        // Pedimos un Strig al usuario y ponemos copia en vacio
        System.out.println("Escribe una cadena de text: ");
        strUsr = input.nextLine();
        palabra = "";

        // Todos los ints los declaramos en 0
        longAct = 0;
        longMax = 0;
        inicioAct = 0;
        inicioMax = 0;
        // Hacemos un for que recorre el String
        for (int i = 0; i < strUsr.length(); i++) {
            // Guardamos el caracter que estamos comprobando
            c = strUsr.charAt(i);

            // if para seguir sumando hasta que encuentre un espacio en blanco (32 es el espacion en ASCII)
            if (c != 32) {
                longAct++;
            } else {
                // Cuando ya no es un espacio en blanco comprobamos si la longitud de la palabra es mayor que la anterior
                if (longAct > longMax) {
                    // En el caso de que lo sea guardamos la longitud actual como la maxima, y el inicio tambien lo guardamos
                    longMax = longAct;
                    inicioMax = inicioAct;
                }
                // Reiniciamos las variables, poniendo el inicio en la posicion actual mas 1 para liego usarla
                longAct = 0;
                inicioAct = i + 1;
            }
        }

        // Comprobamos fuera del for una vez mas ya que la ultima palabra no se comprueba
        if (longAct > longMax) {
            longMax = longAct;
            inicioMax = inicioAct;
        }

        // Guardamos la palabra mas larga en otro String, empezando desde la poscion maxima y terminando 
        for (int i = inicioMax; i < inicioMax + longMax; i++) {
            palabra += strUsr.charAt(i);
        }

        // Printamos los resultados
        System.out.println("Original: " + strUsr);
        System.out.println("Palabra mas larga: " + palabra);
    }
}
