package ud04;
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);

        String cadena = console.nextLine();

        int longitudCadena = cadena.length();
        int cantidadA = 0;

        for (int i = 0; i < longitudCadena; i++){
            char caracter = cadena.charAt(i);
            if (caracter == 'a') {
                cantidadA ++;
            } 

        }
        System.out.println("Hay una cantidad de " + cantidadA + " de el caracter a");
    }
}
// REHACER 