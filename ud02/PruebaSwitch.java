package ud02;
import java.util.Scanner;
public class PruebaSwitch {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        System.out.println("Dime una calificacion (1-10): ");
        int calificacion = sc.nextInt();

        switch (calificacion) {
            case 10:
                System.out.println("Excelente");
                break;
        
            case 9:
                System.out.println("Muy bien");
                break;
            case 8:
            case 7:
                System.out.println("Bien");
                break;
            default:
                System.out.println("Puedes mejorar");    
        }
sc.close();

    }
}
