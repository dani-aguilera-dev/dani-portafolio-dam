package ud04;

import java.util.Scanner;

public class Ejercicio2V2 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in); 

        System.out.println("Introduce la cadena");
        String cadena = console.nextLine();

        System.out.println("Introduce la subcadena a comprobar");
        String subcadena = console.nextLine();

        if (cadena.startsWith(subcadena)) {
            System.out.println("La cadena si empieza por la subcadena");
        } else {
            System.out.println("La cadena no empieza por la subcadena");
        }
    }
}
