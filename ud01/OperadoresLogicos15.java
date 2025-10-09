package ud01;
import java.util.Scanner;
public class OperadoresLogicos15 {
        public static void main(String[] args) {
            

            Scanner console = new Scanner(System.in);


            System.out.println("Introduce tu cadena: ");
            String cadena = console.nextLine();
            
            if (cadena.length() > 3 && cadena.length() < 10) {
                System.out.println("TRUE");
            }else {
                System.out.println("FALSE");
        console.close();
            }
        }
}
