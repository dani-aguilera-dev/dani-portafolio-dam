package ud04;
import java.util.Scanner;
public class Ejercicio6 {
    public static void main(String[] args) {
        
         Scanner console = new Scanner(System.in);
        System.out.println(" Ingrese una cadena");
        String cadena = console.nextLine();

        int longitud = cadena.length();

        int contadorMinusculas = 0;
        int contadorMayusculas = 0;

        for (int i = 0; i < longitud; i ++){
            char caracter = cadena.charAt(i);
            int ascii = caracter;
            if (ascii >= 'A' && ascii <= 'Z') {
                contadorMayusculas ++;
            } else if (ascii >='a' && ascii <= 'z'){
                contadorMinusculas ++;

            }

        }
        System.out.println(" Tiene un total de " + contadorMayusculas + " mayusculas " + " y " + contadorMinusculas + " minusculas.");

    }
}
