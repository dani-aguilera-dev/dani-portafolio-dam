package ud03;
import java.util.Scanner;
public class PerimetroTriangulo {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        System.out.println("Introduce x1");
        double x1 = console.nextDouble();
        System.out.println("Introduce y1");
        double y1 = console.nextDouble();
        
        System.out.println("Introduce x2");
        double x2 = console.nextDouble();
        System.out.println("Introduce y2");
        double y2 = console.nextDouble();
        System.out.println("Introduce x3");
        double x3 = console.nextDouble();
        System.out.println("Introduce y3");
        double y3 = console.nextDouble();

        
     
        double primero =  Math.pow(x2 - x1, 2);
        double segundo =  Math.pow((y2 - y1), 2);
        double AB =  Math.sqrt(primero + segundo);

        double primero1 =  Math.pow(x3 - x2, 2);
        double segundo1 =  Math.pow((y3 - y2), 2);
        double BC =  Math.sqrt(primero1 + segundo1);

        double primero2 =  Math.pow((x1 - x3), 2);
        double segundo2 =  Math.pow((y1 - y3), 2);
        double CA =  Math.sqrt(primero2 + segundo2);

        double suma = AB + BC + CA;

        System.out.println(suma);

    }
}
