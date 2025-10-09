package ud01;
import java.util.Scanner;

public class Suma4 {
    public static void main(String[] args) {
        Scanner consola = new Scanner(System.in);
        int numIncio = 1;
        System.out.println("Introduzca el numero entero");
        int numUsuario = consola.nextInt();
        int suma = numUsuario * (numUsuario + 1) / 2; 

        System.out.println("La suma de todos los enteros desde 1 hasta este numero es:" + suma);

        consola.close();
    }
}
