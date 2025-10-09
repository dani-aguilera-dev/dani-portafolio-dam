package ud02;
import java.util.Scanner;
public class EjemploBucles {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int num = 1;

        while (num != 0) {
            
            System.out.println("Introduce 0 para salir: ");
            num = sc.nextInt();

        }

        System.out.println("Bucle terminado");
        sc.close();
    }
}
