package ud01;

import java.util.Scanner;

public class DecimalEntero10 {
    public static void main(String[] args) {
            Scanner console = new Scanner(System.in);

            System.out.println("Introduce el numero entero: ");
            double num = console.nextDouble();

            int parteEntera = (int) num;
            double parteDecimal =  num -  parteEntera; 
            double parteDecimal1 = Math.round(parteDecimal * 100 ) ;
            double parteDecimalExacta = parteDecimal1 / 100;
            System.out.println("El numero entero indicado es " + num + ", su parte entera es " + parteEntera + " y su parte decimal les igual a " + parteDecimal) ;

    }
}
