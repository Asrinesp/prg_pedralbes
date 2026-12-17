import java.util.Scanner;
import java.util.Random;

public class PerezCarlos_puente_perillos {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        Random rand = new Random();

        // Inicializamos las variables de posicion, avance, trampa y turno
        int posUsr;
        int posBot;
        int avance;
        int trampa;
        boolean turnoUsr;

        // Ponemos las posiciones iniciales a 0 y el turno del usuario a true
        posUsr = 0;
        posBot = 0;
        turnoUsr = true;
        // Se juega mientras nadie llegue a 20
        while(posUsr < 20 && posBot < 20) {
            // Ponemos valor aleatorio a trampa para ver si hay trampa
            trampa = rand.nextInt(4) + 1;

            // Si es el turno del usuario le pedimos un numero del 1 - 3 y comprobamos si ha caido en una trampa
            if(turnoUsr) {
                do {
                    System.out.println("Cuantos tramos quieres avanzar? [1 - 3]");
                    avance = input.nextInt();
                } while(avance < 1 || avance > 3);
                if (trampa == 1) {
                    System.out.println("Has caido en una trampa, retrocedes 2 tramos");
                    posUsr -= 2;
                    if (posUsr < 0) {
                        posUsr = 0;
                    }
                } else {
                    posUsr += avance;
                    System.out.printf("Avanzas %d tramos\n", avance);
                }
            // Si es turno de la maquina le damos un valor aleatorio de 1 - 3 y comprobamos si ha caido en una trampa
            } else {
                avance = rand.nextInt(3) + 1;
                if (trampa == 1) {
                    System.out.println("La maquina ha caido en una trampa, retrocede 2 tramos");
                    posBot -= 2;
                    if (posBot < 0) {
                        posBot = 0;
                    }
                } else {
                    System.out.printf("La maquina avanza %d tramos\n", avance);
                    posBot += avance;
                }
            }
            // Limitamos las posiciones a 20
            posUsr = Math.min(posUsr, 20);
            posBot = Math.min(posBot, 20);

            // Grafica posicion usuario
            System.out.print("U: [");
            for (int i = 0; i < posUsr; i++) {
                System.out.print("=");
            }
            for (int i = posUsr; i < 20; i++) {
                System.out.print("-");
            }
            System.out.printf("] %d/20\n", posUsr);
            // Grafica posicion maquina
            System.out.print("M: [");
            for (int i = 0; i < posBot; i++) {
                System.out.print("=");
            }
            for (int i = posBot; i < 20; i++) {
                System.out.print("-");
            }
            System.out.printf("] %d/20\n", posBot);
            // Cambiamos de turno
            turnoUsr = !turnoUsr;
        }
        // Enseñamos el resultado final de la partida
        System.out.println(posUsr >= 20 ? "Usuario gana la partida" : "Maquina gana la partida");
    }
}
