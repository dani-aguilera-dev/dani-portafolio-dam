package ud01;
import java.util.Scanner;


public class Temperaturas11 {
        public static void main(String[] args) {
            Scanner console = new Scanner(System.in);
            
            System.out.println("Indica si quieres transformar Celsius o Farenheit");
            String magnitudTemperatura = console.nextLine();
            
            if (magnitudTemperatura.equals("Celsius") ) {
                System.out.println("Indique los grados Celsius");
                double gradosCelsius = console.nextInt();
                double gradosFarenheitNuevos = (gradosCelsius * 1.8) + 32;
                System.out.println("Serian " + gradosFarenheitNuevos + " grados Farenheit.");

            } else {
                System.out.println("Indica los grados Farenheit");
                double gradosFarenheit = console.nextInt();
                double gradosCelsiusNuevos = (gradosFarenheit - 32 ) /1.8;
                System.out.println("Serian " + gradosCelsiusNuevos + " grados Farenheit.");

            }

                System.out.println("Finalizado");
                console.close();
        }
}
