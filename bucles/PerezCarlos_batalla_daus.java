import java.util.Random;
import java.util.Scanner;

public class PerezCarlos_batalla_daus {
    public static void main(String[] args) {
        // Inicializamos el generador de numeros randoms
        Random rand = new Random();
        // Inicializamos el scanner
        Scanner input = new Scanner(System.in);

        // Inicializamos las variables de vida, tiradas de dados y para guardar la diferencia
        int vidaUsr;
        int vidaBot;
        int dadoUsr;
        int dadoBot;
        int diferencia;

        // Le ponemos 10 de vida a los jugadores
        vidaUsr = 10;
        vidaBot = 10;
        // Bucle principal que no para hasta que uno de los jugadores se quede sin vida
        while (vidaUsr > 0 && vidaBot > 0) {
            // Tiramos los dados de ambos jugadores
            dadoUsr = rand.nextInt(6) + 1;
            dadoBot = rand.nextInt(6) + 1;
            // Pedimos al usuario que presione enter para lanzar los dados
            System.out.println("Presiona Enter para lanzar los dados...");
            input.nextLine();

            // Enseñamos las tiradas de ambos jugadores
            System.out.printf("Tirada usuario: %d | Tirada bot: %d%n", dadoUsr, dadoBot);

            // Comparamos las tiradas y restamos la diferencia de vida al perdedor
            if (dadoUsr > dadoBot) {
                diferencia = dadoUsr - dadoBot;
                System.out.println("Usuario gana la ronda");
                vidaBot -= diferencia;
            } else if (dadoUsr < dadoBot) {
                diferencia = dadoBot - dadoUsr;
                System.out.println("Bot gana la ronda");
                vidaUsr -= diferencia;
            } else {
                System.out.println("Empate");
            }

            // Enseñamos la vida de ambos jugadores
            System.out.printf("Usuario: %d | Bot: %d%n", vidaUsr, vidaBot);
        }
        // Enseñamos el resultado final de la batalla
        System.out.println(vidaUsr > 0 ? "Usuario gana la batalla" : "Bot gana la batalla");
    }
}