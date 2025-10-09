
import java.util.Scanner;
public class CalcularAreaEntradaConsola {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); 

        System.out.println("Introduce el numero para el radio: ");
        double radio = entrada.nextDouble();


        double area = radio * radio * 3.14159; 


        System.out.println("El area del de radio " + radio + " es " + area);

        entrada.close();



    }
}
