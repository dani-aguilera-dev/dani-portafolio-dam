package ud04;

import java.util.Scanner;

public class Ejercicio21 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);

        String cadenaInvertida = "";
        String cadenaFinal = "";
        String cadena = console.nextLine();
        int longitud = cadena.length();
        for (int i = longitud - 1; i >= 0; i--){
            char caracter = cadena.charAt(i);
            cadenaInvertida += (char)(caracter - 32);
        }

        for (int j = longitud - 1; j >= 0; j--){
            cadenaFinal += cadenaInvertida.charAt(j);
        }
        
        System.out.println(cadenaFinal);
    }
}
