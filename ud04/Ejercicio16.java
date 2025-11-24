package ud04;

import java.util.Scanner;

public class Ejercicio16 {
    public static void main(String[] args) {
    
        Scanner console = new Scanner(System.in);

        String cadena = console.nextLine();
    
    
        String finalString;
        finalString = cadena.replaceFirst("gmail.com", "iesfernandoaguilar.es");
    
        System.out.println(" Su nuevo correo es: ");
        System.out.println(finalString);
    }
}
