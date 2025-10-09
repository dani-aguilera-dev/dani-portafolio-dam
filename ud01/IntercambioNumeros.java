package ud01;
import java.util.Scanner;
public class IntercambioNumeros {
        public static void main(String[] args) {
            Scanner console = new Scanner(System.in);
            
            System.out.println("Introduce el primer numero");
            int num1 = console.nextInt();
            System.out.println("Introduce el segundo numero");
            int num2 = console.nextInt();

            num1 = num1 + num2;
            num2 = num1 - num2;
            num1 = num1 - num2;


            System.out.println("El valor almacenado en num1 es igual a:" + num1 + " y el numero almacenado en num2 es igual a: " + num2 );

        }
}
