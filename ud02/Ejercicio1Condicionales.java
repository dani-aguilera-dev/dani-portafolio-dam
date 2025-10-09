package ud02;
import java.util.Scanner;

public class Ejercicio1Condicionales {
    public static void main(String[] args) {
    
            Scanner console = new Scanner(System.in);

            System.out.println("Este programa sirve para comparar dos numero e indicar si el primer numero es mayor que el segundo");
            System.out.println("Introduce el primer numero");
            int num1 = console.nextInt();
            System.out.println("Introduce el segundo numero");
            int num2 = console.nextInt();


            if (num1 > num2)  {
                System.out.println("El primer numnero es mayor que el segundo"); 
            } else {
                System.out.println("El primer numero no es mayor que el segundo");
            }
            System.out.println("Fin del programa");
            console.close();
    }
}
