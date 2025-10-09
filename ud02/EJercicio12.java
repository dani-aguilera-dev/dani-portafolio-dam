package ud02;
import java.util.Scanner;
public class EJercicio12 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        System.out.println("Introduzca el lado A: ");
        int a = console.nextInt();
        System.out.println("Introduzca el lado B: ");
        int b = console.nextInt();
        System.out.println("Introduzca el lado C: ");
        int c = console.nextInt();
    
        if (Math.pow(a, 2) == Math.pow(b, 2) + Math.pow(c, 2)) {
            System.out.println("El triangulo es un rectangulo");
        }else if (a == b && c == b && c == a) {
            System.out.println("El triangulo es equilatero");
        } else if (a == b || b == c || c == a) {
            System.out.println("El triangulo es isoscéles");
        } else {
            System.out.println("El triangulo es escaleno");
        }
        
        console.close();
    }
}
// MAL REHACER