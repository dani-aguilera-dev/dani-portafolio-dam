package ud04;
import java.util.Scanner;
public class Ejercicio7V2 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        System.out.println(" Ingrese una cadena");
        String cadena = console.nextLine();


        String[] partes = cadena.split(" ");

        int palabras = partes.length;

        System.out.println(palabras);
    }
}
