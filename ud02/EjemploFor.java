package ud02;
import java.util.Scanner;

public class EjemploFor {

    Scanner console = new Scanner(System.in);
    for (int i = 0; i < 10; i++){
        double potencia = Math.pow(i, 2);
        System.out.println("El cuadrado de " + i + " es: " + potencia);
    }


}
