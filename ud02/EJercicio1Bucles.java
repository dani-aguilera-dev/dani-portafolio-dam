package ud02;
import java.util.Scanner;
public class EJercicio1Bucles {
    public static void main(String[] args) {
        

        Scanner console = new Scanner(System.in);

        System.out.println("Introduce el numero: ");
        
        int num = console.nextInt();
        int num2 = 1;
        int calculo = 1;
        
        while (num2 <= num ) {
            calculo *= num2;
            num2++;
        }

        System.out.println("El factorial del numero " + num + " es " + calculo);
    }
}
