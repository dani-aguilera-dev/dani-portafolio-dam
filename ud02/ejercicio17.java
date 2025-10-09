package ud02;
import java.util.Scanner;
public class ejercicio17 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.println("Introduce el tiempo de la llamada (min): ");
        int duracion = console.nextInt();
        if (duracion < 0) {
            System.out.println("Introduce una duracion de llamada valida");
        }

        System.out.println("Introduce el dia de la semana (L:M:X:J:V:S:D)");
        char diaSemana = console.next().charAt(0);
        
        if (diaSemana != 'L' && diaSemana != 'M' && diaSemana != 'X' && diaSemana != 'J' && diaSemana != 'V' && diaSemana != 'S' && diaSemana != 'D' ) {
            System.out.println("No ha introducido un ida valido ");
            return;
        }

        System.out.println("Indique el turno (M - T)");
        char turno = console.next().charAt(0);
        double minutos5 = 1;
        double siguientes2 = 0.70;
        double siguientes3 = 0.80;
        double adelante10 = 0.50;
        double pagoXDuracion = 0;

        if (duracion > 10) {
            pagoXDuracion = minutos5 * 5 + siguientes2 * 2 + siguientes3 * 3 + adelante10 * (duracion - 10);
        } else if (duracion <= 10 && duracion > 7) {
            pagoXDuracion = minutos5 * 5 + siguientes2 * 2 + siguientes3 * duracion;
        }  else if (duracion <= 7 && duracion > 5) {
            pagoXDuracion = minutos5 * 5 + siguientes2 * duracion;
        }   else if (duracion <= 5) {
            pagoXDuracion = minutos5 * duracion;
        }



        double pagoImpuestos = 0;
        if (diaSemana == 'D') {
            pagoImpuestos = pagoXDuracion * 0.03;
        } else if ( turno == 'M') {
        pagoImpuestos = pagoXDuracion * 0.15;
        } else if (turno == 'T') {
        pagoImpuestos = pagoXDuracion * 0.10;
         }
        
         double pagoTOTAL = pagoXDuracion + pagoImpuestos;
         int pagosreal = (int) (pagoTOTAL * 100);
         double pagofinal = (double) pagosreal /100;
         System.out.println("Usted debe pagar " + pagofinal + " euros");
    }



}
