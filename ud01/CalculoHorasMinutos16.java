package ud01;
import java.util.Scanner;
public class CalculoHorasMinutos16 {
        public static void main(String[] args) {
            java.util.Scanner console = new java.util.Scanner(System.in);
            
            System.out.println("Indique la cantidad de minutos: ");
            int minutos = console.nextInt();

            int horas = minutos / 60;
            int resto = minutos % 60;

            System.out.println(minutos + " minutos es igual a " + horas + " horas y " + resto + " minutos");
            console.close();
        }
}
