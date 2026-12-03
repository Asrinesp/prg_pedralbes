import java.util.Scanner;

public class PerezCarlos_T05_20 {
    public static void main (String[] args) {
        // Variable para Scanner
        Scanner input = new Scanner(System.in);

        // El string de usuario y la copia
        String strUsr, cadena, resultado;

        int posicion;

        // Pedimos un String al usuario para la frase
        System.out.print("Frase: ");
        strUsr = input.nextLine();
        // Ahora le pedimos el String que quiere meter
        System.out.print("Cadena: ");
        cadena = input.nextLine();
        // Ahora le preguntamos en que posicion
        System.out.print("Posicion: ");
        posicion = input.nextInt();
        
        // Hacemos que si posicion es un numero mas alto del maximo simplmente la pondremos al final de la frase
        if (posicion > strUsr.length())
            posicion = strUsr.length();
        // Lo mismo pero al reves, si da numero negativo la ponemos al principio
        if (posicion < 0)
            posicion = 0;

        resultado = "";
        // Hacemos un for que recorre el String hasta la posicion
        for (int i = 0; i < posicion; i++) 
            resultado += strUsr.charAt(i);
        // Como resultado ya tiene todo hasta posicion le ponemos la cadena
        for (int i = 0; i < cadena.length(); i++) 
            resultado += cadena.charAt(i);
        // Ahora ponemos el resto del String del usuario
        for (int i = posicion; i < strUsr.length(); i++)
            resultado += strUsr.charAt(i);

        // Printamos el resultado
        System.out.print("Resultat: " + resultado);
    }
}