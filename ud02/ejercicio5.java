package ud02;
import java.util.Scanner;
public class ejercicio5 {
    public static void main(String[] args) {
        
    
    Scanner console = new Scanner(System.in);
    
    System.out.println("Introduzca dos numeros: ");
    int num1 = console.nextInt();
    int num2 = console.nextInt();


    System.out.print("Los numeros pares son: ");
    if (num1%2 == 0 && num2%2 == 0) {
        System.out.print( num1);
        System.out.print( num2);
    } else if (num1%2 == 0) {
        System.out.println(num1);
    } else{
        System.out.println(num2);

    }

    }

}
