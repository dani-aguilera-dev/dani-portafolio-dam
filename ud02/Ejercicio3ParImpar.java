package ud02;
import java.util.Scanner;
public class Ejercicio3ParImpar {
    public static void main(String[] args) {
        

        Scanner console = new Scanner(System.in);
        System.out.println("Este programa determina si el numeor es par o impar");
        System.out.println("Indique el numero a comprobar: ");
        int num = console.nextInt();


        if (num % 2 == 0) {
            System.out.println("El numero es par");
        
        
        } else{
            
            System.out.println("El numero es impar");
        
        }
        console.close();
    }
}
