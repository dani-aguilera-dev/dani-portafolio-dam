package ud04;

import java.util.Scanner;

public class Ejercicio13 {
    public static void main(String[] args) {
        
    Scanner console = new Scanner(System.in);

    String cadena = console.nextLine();

    String repetido = cadena.replace(' ', '_');

    System.out.println(repetido);
    }
}
