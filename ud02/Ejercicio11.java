package ud02;
import java.util.Scanner;
public class Ejercicio11 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.println("Introduce el primer numero: ");
        int num1 = console.nextInt();
        System.out.println("Introduce el segundo numero: ");
        int num2 = console.nextInt();
        System.out.println("Introduce el tercer numero: ");
        int num3 = console.nextInt();

        int mayor = 0;
        int medio = 0;
        int menor = 0;
        if (num1 > num2 && num1 > num3) {
            if (num2 > num3) {
                mayor = num1;
                medio = num2;
                menor = num3;    
            } else {
                mayor = num1;
                medio = num3;
                menor = num2;

            }
        } else if (num2 > num1 && num2 > num3) {
            if (num1 > num3) {
                mayor = num2;
                medio = num1;
                menor = num3;    
            } else {
                mayor = num2;
                medio = num3;
                menor = num1;

            }
        } else if (num3 > num2 && num3 > num1) {
            if (num2 > num1) {
                mayor = num3;
                medio = num2;
                menor = num1;    
            } else {
                mayor = num3;
                medio = num1;
                menor = num2;

            }
        }
        System.out.println(mayor + " " + medio + " " + menor);


    }
}
