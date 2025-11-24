package ud04;
import java.util.Scanner;
public class Ejercicio4 {
public static void main(String[] args) {
    

        Scanner console = new   Scanner(System.in);
        System.out.println(" Introduce una palabra : ");
        String palabra = console.nextLine();
        System.out.println(" Introduce el caracter a buscar:");
        char caracter = console.next().charAt(0);
        int longitud = palabra.length();
        int contador = 0;
        for  (int i = 0 ; i < longitud ; i ++){
            char caracteres = palabra.charAt(i);
            if (caracteres == caracter) {
                contador ++;
            }
        }

        System.out.println("Hay un total de " + contador + " " + caracter);
    }
}
