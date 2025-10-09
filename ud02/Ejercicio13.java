package ud02;
import java.util.Scanner;
public class Ejercicio13 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        
        System.out.println("Introduce el año: ");
        int año = console.nextInt();


        if (año%4 == 0  && año%100 != 0 || año%400 == 0) {
            System.out.println("El año es bisiesto.");

        } else {
            System.out.println("El año no es bisiesto.  ");

        } 

    }
}
