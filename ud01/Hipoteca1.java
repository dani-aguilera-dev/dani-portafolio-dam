package ud01;
import java.util.Scanner;
public class Hipoteca1 {
    public static void main(String[] args) {
        
    Scanner consola = new Scanner(System.in);

        System.out.println("Este programa calcula los pagos mensuales de la hipoteca.");
        System.out.println("Monto del prestamo  : ");
        double prestamo = consola.nextDouble();
        System.out.print("Numero de años        : ");
        int años = consola.nextInt();
        System.out.print("Tasa de intereses (%)    :");
        double tasa = consola.nextDouble();
        System.out.println();


        int n = 12 * años;
        double c = tasa / 12.00 / 100.0;

        double pago = prestamo * c * Math.pow((1) + c, n) / (Math.pow(1 + c, n) - 1);

        System.out.println("Pago mensual = $" + pago);
        consola.close();
    }
}
