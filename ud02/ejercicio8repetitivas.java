package ud02;
import java.util.Scanner;

public class ejercicio8repetitivas {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        
        System.out.println("Introduce la base (número real): ");
        double base = console.nextDouble();
        
        int exponente;
        do {
            System.out.println("Introduce el exponente (entero positivo): ");
            exponente = console.nextInt();
            
            if (exponente < 0) {
                System.out.println("Error: El exponente debe ser positivo.");
            }
        } while (exponente < 0);
        
        double resultado = 1;
        
        if (exponente == 0) {
            resultado = 1;
        } else {
            for (int i = 0; i < exponente; i++) {
                resultado *= base;
            }
        }
        
        System.out.println(base + " elevado a " + exponente + " es igual a " + resultado);
    }
}