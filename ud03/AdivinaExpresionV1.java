package ud03;

import java.util.Random;
import java.util.Scanner;

public class AdivinaExpresionV1 {
    public static void main(String[] args) {
         Random id = new Random();
        Scanner console = new Scanner(System.in);
        int num1 = id.nextInt(5) + 1;
        int num2 = id.nextInt(5) + 1;
        int resultado = num1 + num2;
        int respuestaUsuario;

        
        do {
            System.out.print("Resuelve " + num1 + " + " + num2 + " = ");
            respuestaUsuario = console.nextInt();

            if (respuestaUsuario != resultado) {
                System.out.println("Respuesta incorrecta");
            }
        } while (respuestaUsuario != resultado);
        System.out.println("Respuesta correcta");
    }
}
