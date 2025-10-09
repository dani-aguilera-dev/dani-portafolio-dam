package ud02;
import java.util.Scanner;
public class Ejercicio18 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        
        System.out.print("Introduce el numero de la cara");
        int numeroDado = console.nextInt();

        switch (numeroDado) {
            case 1:
                System.out.println("En la cara opuesta esta el 6");
                break;
            case 2:
                System.out.println("En la cara opuesta esta el 5");
                break;
            case 3:
                System.out.println("En la cara opuesta esta el 4");
                break;
            case 4:
                System.out.println("En la cara opuesta esta el 3");
                break;
            case 5:
                System.out.println("En la cara opuesta esta el 2");
                break;
            case 6:
                System.out.println("En la cara opuesta esta el 1");
                break;
            default:
                System.out.println("ERROR: número incorrecto");
                break;
        }
    }
}
