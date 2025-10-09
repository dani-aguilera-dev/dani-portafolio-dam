package ud02;
import java.util.Scanner;
public class Ejercicio2Condicionales {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.println("Este programa determina si el numero es positivo o negativo");
        System.out.println("Introduce un numero: ");
        double num1 = console.nextInt();
        
        if (num1 > 0) {
            System.out.println("El numero es positivo");
    
            
        }else if (num1 < 0) {
            System.out.println("El numero es negativo");
        }else {
            System.out.println("Error 0 no es valido");

        }
        console.close();
    }
}
