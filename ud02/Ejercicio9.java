package ud02;
import java.util.Scanner;
public class Ejercicio9 {


    public static void main(String[] args) {
        
    

    Scanner console = new Scanner(System.in);
    System.out.println("Este programa calcula la potencia del numero indicado: ");
    System.out.println("Introduce la base");
    int base = console.nextInt();
    System.out.println("Introduce el exponente: ");
    int exponente = console.nextInt();
    double potencia;
    
    
        if ( exponente > 0 ) {
            potencia = (double) Math.pow( base, exponente);
        } else if (exponente == 0) {
            potencia = 1;
            System.out.println(potencia);
        } else {
            potencia = (double) 1 / Math.pow(base, -exponente);
        }
    
    
    System.out.println("La potencia es igual a: " + potencia);
    console.close();
    }


}
