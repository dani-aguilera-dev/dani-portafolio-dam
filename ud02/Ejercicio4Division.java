package ud02;
import java.util.Scanner;
public class Ejercicio4Division {

    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);

        System.out.println("Este programa permite realizar una division de dos numeros");
        System.out.println("Indique el dividendo: ");
        int dividendo =  console.nextInt();
        System.out.println("Indique el divisor: ");
        int divisor = console.nextInt();


        
        if (divisor == 0 || dividendo == 0) {

            System.out.println("Error el dividendo ni el divisor puede ser 0 ");
            
        } else {
            int division = dividendo / divisor;
            int resto = dividendo % divisor;
            System.out.println("La division es igual a: " + (double)division + " y el resto es igual a " + resto);


        }
        System.out.println("Fin del programa");
    }
}
