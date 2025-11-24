package ud04;
import java.io.Console;
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {

        Scanner console = new Scanner(System.in);

        String palabra = console.nextLine();
        int longitud = palabra.length();
        String letras = palabra.substring(0, 2);
        
        String ultimas = palabra.substring( longitud - 3);
        String cadaDos = " ";
        String derecho = " ";
        System.out.println(letras);
        System.out.println(ultimas);
        
        int contador = 0;
        for (int i = longitud ; i > 0; i -= 2){
            String par = palabra.substring(contador,contador + 1);
            cadaDos += par;
            contador += 2;
        
        }

        System.out.println(cadaDos);
    }
}
