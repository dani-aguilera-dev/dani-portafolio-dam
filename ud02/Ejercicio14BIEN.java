package ud02;
import java.util.Scanner;

public class Ejercicio14BIEN {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);

        System.out.println("Introduzca el dia: ");
        int dia = console.nextInt();
        System.out.println("Introduce un mes (1-12): ");
        int mes = console.nextInt();
        System.out.println("Introduce un año: ");
        int año = console.nextInt();

        
        boolean esBisiesto = (año % 4 == 0 && año % 100 != 0) || (año % 400 == 0);
        
       
        if (año <= 0 || mes < 1 || mes > 12 || dia < 1 || dia > 32) {
            System.out.println("La fecha es incorrecta");
            return;
        }
        
        
        boolean fechaCorrecta = true;
        
        switch (mes) {
            case 1: case 3: case 5: case 7: case 8: case 10: case 12:
                fechaCorrecta = (dia <= 31);
                break;
            case 4: case 6: case 9: case 11:
                fechaCorrecta = (dia <= 30);
                break;
            case 2:
                if (esBisiesto) {
                    fechaCorrecta = (dia <= 29);
                } else {
                    fechaCorrecta = (dia <= 28);
                }
                break;
        }
        
       
        if (fechaCorrecta) {
            System.out.println("La fecha es correcta");
        } else {
            System.out.println("La fecha es incorrecta");
        }
        
        console.close();
    }
}
