package ud03;

import java.util.Random;
import java.util.Scanner;

public class DistanciaEuclidina {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        System.out.println("Introduce x1");
        int x1 = console.nextInt();
        System.out.println("Introduce x2");
        int x2 = console.nextInt();
        System.out.println("Introduce y1");
        int y1 = console.nextInt();
        System.out.println("Introduce y2");
        int y2 = console.nextInt();
        double primero =  Math.pow((x2 - x1), 2);
        double segundo =  Math.pow((y2 - y1), 2);
        double DistanciaEuclidina =  Math.sqrt(primero + segundo);

        System.out.println(DistanciaEuclidina);



    }
}
