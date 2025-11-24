package ud04;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);


        String cadena = console.nextLine();

        int longitudCadena = cadena.length();


        for (int i = 0; i < longitudCadena; i++){
            char caracter = cadena.charAt(i);
            System.out.print(caracter + " ");

        }
        
    }
}
