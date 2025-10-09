package ud01;
import java.util.Random;
import java.util.Scanner;
public class EjemploScanner {
        public static void main(String[] args) {
            Scanner scanner = new Scanner(System.in);

            System.out.println("Introduce un numero: ");
            int number = scanner.nextInt();

            scanner.skip("\n");


            System.out.print("Introduce un texto: ");
            String text = scanner.nextLine();

            System.out.println("Numero: " + number);
            System.out.println("Texto: " + text);

            scanner.close();

        

        }
}
