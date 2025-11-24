package Examen;
import java.util.Scanner;
import java.util.Random;


public class JuegoPig {
    public static void main(String[] args) {
        Random id = new Random();
        Scanner console = new Scanner(System.in);
        //Definicion de la variables y de las constatnes nombre y puntuacion
        int dado1;
        int dado2;
        final String nombre = "Jugador";
        final int puntuacion = 30;
        int total = 0;
        int rondas = 0;
        int puntosTirada = 0;
        int tiradas = 0;
        int puntosRonda = 0;
        int uno = 0;
        int numeroUnos = 0;
        int dobleUno = 0;
        int numeroDobles = 0;
        int mayor = 0;
        double RondasExitosas = 0;
        double mediaRondas;
        double PorcentajeRondasExitosas;
        boolean ronda = true;
        char respuesta;

        System.out.println(" === JUEGO PIG SIMPLIFICADO ===");
        System.out.println("Objetivo: Alcanzar 30 puntos en el menor numero de rondas posible.");

        System.out.println(" ");
        System.out.println(" Reglas del juego:");
        System.out.println( " - En cada ronda, lanzzas dos dados y acumulas los puntos obtenidos.");
        System.out.println(" - Si sale un 1 en cualquiera de los dados, pierdes los puntos obtenidos de esa ronda.");
        System.out.println(" - Si salen dos 1, pierdes todos tus puntos acumulados hasta ahora.");
        System.out.println(" - En una ronda puedes: plantarte para asegurar los puntos de la ronda y pasar a la siguiente.");
        System.out.println(" - o puedes seguir tirando: arriesgarte perder los puntos de la ronda si sale un 1, pero puede ayudar a alcanzar el objetivo en menos rondas.");

        // Bucle principal de la partida
        do{
            // Bucle de rondas con salida a traves de booleano
            while (ronda = true) {
                dado1 = id.nextInt(5) + 1;
                dado2 =  id.nextInt(5) + 1;
                puntosTirada = dado1 + dado2;
                puntosRonda += puntosTirada;
                rondas += 1;    
                if (puntosTirada > mayor) {
                    mayor = puntosTirada;
                }
                System.out.println(" ");
                System.out.println("---- RONDA " + (rondas) + "----");
                
                // Con es if se define cual de los tres casos posibles con los dados se considera, con acumulador de tiradas y comprobacion de rondas exitosas
                if (dado1 == 1 && dado2 == 1) {
                    dobleUno ++;
                    numeroDobles += dobleUno;
                    total = 0;
                    System.out.println(" ");
                    System.out.println("Lanzas los dados... obtiene " + dado1 + " " + dado2);
                    System.out.println(" DOBLE 0 - PIERDES TODOS LOS PUNTOS ACUMULADOS");
                    System.out.println("Puntos acumulados: " + (total));
                    tiradas++;
                    break;

                } else if (dado1 == 1 || dado2 == 1) {
                    uno ++;
                    numeroUnos += uno;
                    puntosRonda = 0;
                    total -= puntosRonda;
                    System.out.println(" ");
                    System.out.println("Lanzas los dados... obtiene " + dado1 + " " + dado2);
                    System.out.println(" UN DADO TENIA VALOR 1 - PASANDO A LA SIGUIENTE RONDA");
                    System.out.println("Puntos acumulados: " + (total));
                    tiradas ++;
                     
                    break;
                } else {
                    System.out.println(" ");
                    total += puntosTirada;
                    System.out.println("Lanzas los dados... obtiene " + dado1 + " " + dado2);
                    System.out.println("Puntos acumulados: " + (total));
                    tiradas ++;
                   
                }
                
                
                
                puntosTirada = 0;

                if (total >= 30) {
                    System.out.println(" Has alcanzado el objetivo de 30 puntos !!!");
                    break;
                } else {
                    System.out.println("¿Quieres plantarte (p) o seguir tirando (s)? ");
                    respuesta = console.next().charAt(0);}
                    System.out.println("PUNTUACION TOTAL: " + total);
                    if (respuesta == 's') {
                        rondas --;
                    
                        if (uno == 0 && dobleUno == 0) {
                        RondasExitosas ++;
                        } 
                    } else if (respuesta == 'p') {
                        ronda = false;
                        if (uno == 0 && dobleUno == 0) {
                        RondasExitosas ++;
                        } 
                    } else {
                        System.out.println(" ERROR DE ENTRADA - AVANZANDO RONDA");
                    }
                } 
            
            uno = 0;
            dobleUno = 0;  
            puntosRonda = 0;
            
            
        } while (total < puntuacion);
        
        // EN ESTE APARTADO PONGO DOS DECIMALES A LA MEDIA DE RONDAS  RONDAS EXITOSAS y PORCENTAJE DE RONDAS EXITOSAS
        mediaRondas = (double) total / rondas;
        mediaRondas = (int)(mediaRondas * 100);
        mediaRondas = (double) mediaRondas / 100;
        RondasExitosas = (int) (RondasExitosas * 100);
        RondasExitosas = (double) RondasExitosas /100;
        PorcentajeRondasExitosas = (double) ((RondasExitosas * 100)/rondas);
        PorcentajeRondasExitosas = (int)PorcentajeRondasExitosas * 100;
        PorcentajeRondasExitosas = (double) PorcentajeRondasExitosas / 100;
        
        System.out.println(" ");
        System.out.println(" ");
        System.out.println(" === FIN DE LA PARTIDA === ");
        System.out.println("Peppa Pig ha alcanzado " + total + " puntos en " + rondas + " rondas.");
        System.out.println(" Veces que salio un 1: " + numeroUnos);
        System.out.println(" Veces que salieron dos 1: " + numeroDobles);
        System.out.println(" Porcentaje de rondas exitosas (sin perder puntos por 1): " + PorcentajeRondasExitosas + "%" );
        System.out.println(" Tiradas totales: " + tiradas );
        System.out.println(" La mayor puntuacion registrada en ronda es " + mayor);
        System.out.println(" Promedio de puntos por rondas " + mediaRondas);
        System.out.println(" ");
    }

}
