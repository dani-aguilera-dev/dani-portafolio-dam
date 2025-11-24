package ud04;
import java.util.Scanner;
import java.util.Random;


public class JuegoPigV2 {
    public static void main(String[] args) {
        final int OBJETIVO = 30;
        final String JUGADOR = "Pepa Pig";
        Random id = new Random();
        Scanner console = new Scanner(System.in);
        System.out.println(" === JUEGO PIG SIMPLIFICADO ===");
        int ronda = 1;
        int puntosPartida = 0;
        boolean finPartida = false;
        while (!finPartida) {
            
            
            System.out.println(" ---- " + ronda + " ----");
            int puntosRonda = 0;
            boolean finRonda = false;
            while (!finRonda) {
                int dado1 = id.nextInt(6) + 1;
                int dado2 = id.nextInt(6) + 1;
                
                System.out.println("Lanza los dados.... obtiene " + dado1 + " y " + dado2);
                ronda ++;

                if (dado1 == 1 && dado2 == 1) {
                    puntosPartida = 0;
                    finRonda = true;

                } else if (dado1 == 1 || dado2 == 1) {
                    puntosRonda = 0;
                    finRonda = true;
                } else{
                    int suma = dado1 + dado2;
                    puntosRonda += suma;
                    System.out.println(suma);
                    System.out.println("Puntos acumulados esta ronda: " + puntosRonda);
                    if (puntosPartida + puntosRonda >= OBJETIVO) {
                        System.out.println("Has alcanzado el objetivo de " + OBJETIVO + " puntos!");
                        finRonda = true;
                        finPartida = true;
                    } else{
                        System.out.println(" ¿Quieres plantarte (p) o seguir tirando (s)");
                        char opcion = console.nextLine().charAt(0);
                        if (opcion == 'p' || opcion == 'P') {
                            puntosPartida += puntosRonda;
                            finRonda = true;
                        }
                    }
                }
            }
            if (!finPartida) {
                System.out.println("PUNTUACION TOTAL: " + puntosPartida + " puntos");
            }
        }
    }
}
