package ud04;

import java.util.Scanner;

public class Ejercicio12 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);

        String cadena = console.nextLine();

        int longitud = cadena.length();
        Character caracter = console.next().charAt(0);
        String cadenaFinal = String.valueOf(caracter);

        String cadenaX = cadenaFinal.repeat(longitud);
        
        System.out.println(cadenaX);
    }
}
