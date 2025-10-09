package ud02;
import java.util.Scanner;
public class Ejercicio10ParImpar {
    public static void main(String[] args) {
            Scanner console = new Scanner(System.in);

            System.out.print("Introduce un numero entero: ");
            int num = console.nextInt();
            int i = 1;
        
        while (num >= i) {
            
                if (num < i + 2) {
            System.out.println(i);

            } else {
            System.out.print(i + ",");

            } 
            i = i + 2;
        }
        System.out.println();
    }
}
