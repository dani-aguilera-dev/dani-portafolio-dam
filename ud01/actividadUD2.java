package ud01;
import java.util.Scanner;
public class ActividadUD2 {

    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);

        System.out.println("Introduzca el numero a dividir: ");
        int dividendo = console.nextInt();
        System.out.println("Introduzca el divisor: ");
        int divisor = console.nextInt();


        if (divisor == 0) {
            System.out.println("error no se puede dividir entre cero");

            
        } else { 
            
           
            double division = dividendo / (double) divisor;
            System.out.println("La division es igual a " + division);
        }
        console.close();

    }
}
