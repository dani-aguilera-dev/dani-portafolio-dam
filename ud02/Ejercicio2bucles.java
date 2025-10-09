package ud02;
import java.util.Scanner;
public class Ejercicio2bucles {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);

        int num = 1;
        int suma = 0;
        int ejecucion = 0;
        int media;
        int num2;
         System.out.println("Introduce numeros");
            num2 = console.nextInt();
        while ( num2 != 0){
            System.out.println("Introduce numeros");
            num2 = console.nextInt();
            suma += num2;
            ejecucion ++;
        }
        media = suma / (ejecucion -1);
        System.out.println("La media de los numeros es igual a " + media );



    }
}
