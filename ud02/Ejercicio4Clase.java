package ud02;
import java.util.Scanner;
public class Ejercicio4Clase {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);

        System.out.println("Indique un numero entero: ");
        int num1 = console.nextInt();
        int n = 0;

        while (num1 > n) {

            System.out.println(n);
            n++;
        }
        System.out.println("Bucle terminado");
    }
}
