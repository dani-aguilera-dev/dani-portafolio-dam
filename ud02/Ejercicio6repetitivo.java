package ud02;
import java.util.Scanner;
public class Ejercicio6repetitivo {
    public static void main(String[] args) {
        
    
        Scanner console = new Scanner(System.in); 
        System.out.println("Introduce el numero del que quieres la tabla: ");
        int num = console.nextInt();
        int multiplicacion = 0;
        int multiplicador = 1;
       
       
        for (int numero = 1; numero <= 10; numero ++){
        
        multiplicacion = num * multiplicador;
        System.out.println(num + " por " + multiplicador  + " es igual a " + multiplicacion);
        multiplicador ++;
        }
}
}