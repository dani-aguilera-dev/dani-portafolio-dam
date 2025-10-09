import java.util.Scanner;

public class Hipoteca {
    public static void main(String[] args) {
        
       Scanner consola = new Scanner(System.in);
        System.out.println("Introduzca el prestamo");
        double prestamo = consola.nextDouble();
        
        
        System.out.println("Introduzca los años de hipoteca");
         int años = consola.nextInt();
        

        
       
       System.out.println("Introduzca el interes (%)");
       double tasa = consola.nextDouble();
        System.out.println();
        
       
       
        int n = 12 * años;
        double c = tasa / 100 / n;
        System.out.println();
        double pago = prestamo * c * Math.pow(1 + c, n) / (Math.pow(1 + c, n) - 1);

        System.out.println("El pago mensual es de " + pago + "$" );
    }

}
