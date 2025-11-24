package ud04;
import java.util.Scanner;

public class Ejercicio18 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        

        
        int dia = console.nextInt();
        int mes = console.nextInt();
        int año = console.nextInt();
    
        
        String textoFormateado = String.format(("La fecha es igual a %02d/%02d/%04d"), dia, mes , año);

        System.out.println(textoFormateado);        

    }
}
