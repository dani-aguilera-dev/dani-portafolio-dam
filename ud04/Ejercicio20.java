package ud04;

import java.util.Scanner;

public class Ejercicio20 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);

        String cadena = console.nextLine();
        cadena = cadena.replace(" ", "").toUpperCase();
        int longitud = cadena.length();
        int contador = 0;
        boolean pangrama = true;
       
        for (char letra = 'A'; letra <= 'Z'; letra++) {
       
            int comprobacion = cadena.indexOf(letra);
            
            if (comprobacion == -1) {
                pangrama = false;
                break;
            } else {
                contador ++;
            }
   
      
        }
        System.out.println(pangrama);

    }
}
