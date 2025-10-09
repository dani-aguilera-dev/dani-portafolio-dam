package ud02;
import java.util.Scanner;
public class Ejercicio19{
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in); 
        System.out.print("Introduce el dia de la semana [1-7]");
        int dia = console.nextInt();


        switch (dia) {
            case 1:
                System.out.println("El dia indicado es Lunes");
                break;
            case 2:
                System.out.println("El dia indicado es Martes");
                break;
            case 3:
                System.out.println("El dia indicado es Miercoles");
                break;
            case 4:
                System.out.println("El dia indicado es Jueves");
                break;
            case 5:
                System.out.println("El dia indicado es Viernes");
                break;
            case 6:
                System.out.println("El dia indicado es Sabado");
                break;
            case 7:
                System.out.println("El dia indicado es Domingo");
                break;
            default:
                System.out.println("ERROR: Dia no indicado");
                break;
        }
    console.close();
    }
}