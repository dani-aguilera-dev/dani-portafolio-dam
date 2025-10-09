package ud02;
import java.util.Scanner;
public class Ejercicio5Multiplos {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        System.out.println("Este programa detecta si el numero indicado es multiplo de 2 de 5 o de ambos");
        System.out.println("Indica el numero: ");
        int num = console.nextInt();
        boolean multiplo2 = num%2==0;
        boolean multiplo5 = num%5==0;

        
        if (multiplo2 && multiplo5) {
            System.out.println("El numero es multiplo de 2 y 5");            
        }else if (multiplo2) {
            System.out.println("El numero es multiplo de 2");
        }else if (multiplo5){
            System.err.println("El numero es multiplo de 5");
        }else {
            System.out.println("El numero no es ni multiplo de 2 ni de 5");
        }

        System.out.println("Fin del programa");
        console.close();
    }
}
