package ud03;

import java.util.Scanner;

public class RedondeDosDecimales {
    public static void main(String[] args) {

        System.out.println("Introduce un el numero a redondear");
        Scanner console = new Scanner(System.in); 
        double num = console.nextDouble();
        double  numero  = (int) (num *100);
        System.out.println(numero / 100);
    
    }
}
