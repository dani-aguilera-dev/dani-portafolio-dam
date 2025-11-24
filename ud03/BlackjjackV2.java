package ud03;
import java.util.Random;
import java.util.Scanner;

public class BlackjjackV2 {
    public static void main(String[] args) {
        
        Random id = new Random();
        Scanner console = new Scanner(System.in);

        int dinero  = 500;
        int carta1;
        int carta2;
        int siguiente;
        int total;
        int totalPC;
        int cartaMesa;
        int cartaMesa2;
        int apuesta;
        char respuesta;
        

        System.out.println("---BLACKJACK SIMPLIFICADO ---");

        do {

            System.out.println("Dinero actual: " + dinero );
            System.out.println("Cuanto quieres apostar ??? : ");
            apuesta = console.nextInt();


            if (apuesta > dinero) {
                System.out.println("ERROR NO SE PUEDE APOSTAR MAS DE LOS QUE SE TIENE");
                continue;
            } 

            carta1 = id.nextInt(10) + 1;
            carta2 = id.nextInt(10) + 1;
            total  = carta1 + carta2;
            cartaMesa = id.nextInt(10) + 1;
            cartaMesa2 = id.nextInt(10) + 1;
            totalPC = cartaMesa + cartaMesa2;
            System.out.println("Tus cartas: " + carta1 + " " + carta2 + " en total " + total);
            System.out.println("Carta visible de la mesa " + cartaMesa);

            
            while (total < 21) {
                System.out.println("Que elige plantarse o seguir (S - P): ");
                respuesta = console.next().charAt(0);

                if (respuesta == 'P') {
                    System.out.println(" La otra carta era " + cartaMesa2);
                    break;
                } else if (respuesta == 'S') {
                    siguiente = id.nextInt(10) + 1;
                    System.out.println("Ha sacado " + siguiente + ".");
                    total += siguiente;
                    System.out.println("Y tienes un total de: " + total + ".");
                }
            }
            
            if (total > 21) {
                System.out.println("HAS PERDIDO!!!");
                System.out.println("Has perdido " + apuesta + " monedas.");
                dinero -= apuesta;
                continue;
            } 

            while (total >= totalPC && total != 21 ) {
                siguiente = id.nextInt(10) + 1;
                System.out.println("Siguiente carta PC: " + siguiente);
                totalPC += siguiente;
            }
            System.out.println("En total el PC tiene: " + totalPC);

            if (total <= 21 && totalPC > 21) {
                System.out.println("HAS GANADO");
                System.out.println("Ha ganado en puesta " + apuesta + " monedas");
                dinero += apuesta;
            } else if (total == totalPC) {
                System.out.println("Hemos empatado nada para ninguno");
            } else if (totalPC > total && totalPC <= 21) {
                System.out.println("HAS PERDIDO!!!");
                System.out.println("Has perdido " + apuesta + " monedas.");
                dinero -= apuesta;
            }
        } while (dinero != 0 );
    }
}   
