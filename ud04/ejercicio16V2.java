package ud04;

import java.util.Scanner;

public class ejercicio16V2 {
    public static void main(String[] args) {
        

        Scanner console = new Scanner(System.in);

        String cadena = console.nextLine();
        int index = cadena.indexOf('@');
        System.out.println(index);
        String primeraParte = cadena.substring(0, index);
        System.out.println(primeraParte);

    
        
        System.out.println();
        System.out.println(" Su nuevo correo es: ");
        System.out.println(primeraParte + "@iesfernandoaguilar.es");

    
    }
}

