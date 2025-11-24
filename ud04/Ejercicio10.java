package ud04;

import java.util.Scanner;

public class Ejercicio10 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);

        String cadena = console.nextLine();

        char caracter1 = console.next().charAt(0);

        char caracter2 = console.next().charAt(0);

        String cadenaFinal = cadena.replace(caracter1, caracter2);

        System.out.println(cadenaFinal);
    }
}
