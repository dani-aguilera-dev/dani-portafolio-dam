package ud04;

import java.util.Scanner;

public class Ejercicio22 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        String letras = "TRWAGMYFPDXBNJZSQVHLCKE";

        System.out.println("Introduce el numero de tu dni.");
        String dni = console.nextLine();

        String numeros = dni.substring(0, 8);
        Integer numero = Integer.valueOf(numeros);

        int letraNumero = numero % 23;

        Character letra = letras.charAt(letraNumero);

        System.out.println(letra);

        if (letra.equals(dni.charAt(8))) {
            System.out.println("Todo okey");
        }else {
            System.out.println("La letra es incorrecta");
        }

    }
}
