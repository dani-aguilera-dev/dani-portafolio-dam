package ud04;

import java.util.Scanner;

public class Ejercicio11 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        System.out.println("Introduce la cadena: ");
        String cadena = console.nextLine();

        String cadenaMayus = cadena.toUpperCase();
        String cadenaMinus = cadena.toLowerCase();

        System.out.println(" En minuscula es: " + cadenaMinus);
        System.out.println(" En mayuscula es igual a: " + cadenaMayus);
    }
}
