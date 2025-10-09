package ud02;
import java.util.Scanner;
public class Ejercicio14 {
    public static void main(String[] args) {
        

        Scanner console = new Scanner(System.in);

        System.out.println("Introduzca el dia: ");
        int dia = console.nextInt();
        System.out.println("Introduce un mes (1-12): ");
        int mes = console.nextInt();
        System.out.println("Introduce un año : ");
        int año = console.nextInt();

        if ((año%4 == 0 && año % 100 != 0) || año%400 == 0  ) {
            if (dia <= 31 && mes == 1 || mes == 3 || mes == 5 || mes == 7 || mes == 8 || mes == 10 || mes == 12 && año > 0) {
                System.out.println("La fecha es correcta");
            } else if (dia > 31 || año < 0 && mes == 1 || mes == 3 || mes == 5 || mes == 07 || mes == 8 || mes == 10 || mes == 12 || mes > 12 ) {
                System.out.println("la fecha es incorrecta");
            } else if (dia > 31 || año > 0 && mes == 1 || mes == 3 || mes == 5 || mes == 07 || mes == 8 || mes == 10 || mes == 12 || mes > 12 ) {
                System.out.println("la fecha es incorrecta");
            }else if (dia <= 29 && dia > 0 && mes == 2 && año > 0) {
                System.out.println("La fecha es correcta");
            } else if (dia > 29 && mes == 2 && año < 0 ) {
                System.out.println("la fecha es incorrecta");
            } else if (dia > 29 && mes == 2 && año > 0 ) {
                System.out.println("la fecha es incorrecta");
            }else if (dia <= 30 && mes == 4 || mes == 6 || mes == 9 || mes == 11 && año > 0) {
                System.out.println("La fecha es correcta");
            } else if (dia > 30 &&  mes == 4 || mes == 6 || mes == 9 || mes == 11 || mes > 12 && año < 0 ) {
                System.out.println("la fecha es incorrecta");
            }  else if (dia > 30 &&  mes == 4 || mes == 6 || mes == 9 || mes == 11 || mes > 12 && año > 0 ) {
                System.out.println("la fecha es incorrecta");
            }
            

        } else {
            if (dia <= 31 && mes == 1 || mes == 3 || mes == 5 || mes == 7 || mes == 8 || mes == 10 || mes == 12 && año > 0) {
                System.out.println("La fecha es correcta");
            } else if (dia > 31 && año < 0 && mes == 1 || mes == 3 || mes == 5 || mes == 07 || mes == 8 || mes == 10 || mes == 12 || mes > 12 ) {
                System.out.println("la fecha es incorrecta");
            } else if (dia > 31 && año > 0 && mes == 1 || mes == 3 || mes == 5 || mes == 07 || mes == 8 || mes == 10 || mes == 12 || mes > 12 ) {
                System.out.println("la fecha es incorrecta");
            }else if (dia <= 28 && dia > 0 && mes == 2 && año > 0) {
                System.out.println("La fecha es correcta");
            } else if (dia > 28 && mes == 2 && año < 0 ) {
                System.out.println("la fecha es incorrecta");
            } else if (dia > 28 && mes == 2 && año > 0 ) {
                System.out.println("la fecha es incorrecta");
            }else if (dia <= 30 && mes == 4 || mes == 6 || mes == 9 || mes == 11 && año > 0) {
                System.out.println("La fecha es correcta");
            } else if (dia > 30 &&  mes == 4 || mes == 6 || mes == 9 || mes == 11 || mes > 12 && año < 0 ) {
                System.out.println("la fecha es incorrecta");
            }  else if (dia > 30 &&  mes == 4 || mes == 6 || mes == 9 || mes == 11 || mes > 12 && año > 0 ) {
                System.out.println("la fecha es incorrecta");
            }
        } 
    }
}
