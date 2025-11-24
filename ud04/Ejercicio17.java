package ud04;
import java.util.Scanner;

public class Ejercicio17 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);

        System.out.println("Introduce tu dinero");
        double numero = console.nextDouble();

        int decimal = (int) numero;

        int centimos =(int) ((numero - decimal) * 100); 

        System.out.println(decimal + " euros y " + centimos + " céntimos.");

    }
}
