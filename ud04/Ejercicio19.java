package ud04;

import java.util.Scanner;

public class Ejercicio19 {
    public static void main(String[] args) {
        
        
        
        Scanner console = new Scanner(System.in);
        System.out.println(" Ingrese una cadena");
        String cadena = console.nextLine();
        // Se eliminan los espacios y se pone todo el texto en mayuscula
        cadena = cadena.toUpperCase().replace(" ", "");
        boolean palindromo;

        // Variable que almacena los caracteres invertidos
        String invertido = "";
    
        int longitud = cadena.length();
        
        for (int i = longitud-1 ; i >= 0 ; i --){
            
            invertido += cadena.charAt(i);
        }
        char ultimoC = cadena.charAt(longitud - 1 );
        char ultimoI = invertido.charAt(longitud - 1);
        

        do {
            if (ultimoC == ultimoI) {
                palindromo = true;
                longitud --;
            } else {
                palindromo = false;
                break;}

            if (longitud == 0) {
                continue;
            }
            ultimoC = cadena.charAt(longitud - 1 );
            ultimoI = invertido.charAt(longitud - 1);
        } while (0 < longitud - 1);

        System.out.println(palindromo);
        console.close();
    }
}
