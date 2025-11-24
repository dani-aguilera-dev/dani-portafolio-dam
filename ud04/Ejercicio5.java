package ud04;
import java.util.Scanner;
public class Ejercicio5 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        System.out.println(" Ingrese una cadena");
        String cadena = console.nextLine();

        int longitud = cadena.length();

        int contadorLetras = 0;
        int contadorDigito = 0;

        for (int i = 0; i < longitud; i ++){
            char caracter = cadena.charAt(i);
            int ascii = caracter;
            if (ascii >= '0' && ascii <= '9') {
                contadorDigito ++;
            } else if ( ascii >= 'A' && ascii <= 'Z' || ascii >='a' && ascii <= 'z'){
                contadorLetras ++;

            }

        }
        System.out.println(" Tiene un total de " + contadorDigito + " numeros " + " y " + contadorLetras + " letras.");

    }
}
