package ud02;
import java.util.Scanner;
public class ejercicio3 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        System.out.print("Introduce la cantidad de numeros a introducir");
        int numMayor = 0;
        int numMenor = 0;
        int numIgual = 0;

        for (int numerosIntroducir = console.nextInt(); numerosIntroducir > 0 ; numerosIntroducir-- ){
            System.out.print("Introduce un numero: ");
            int num = console.nextInt();

            if (num > 0) {
                numMayor ++;
            } else if (num < 0) {
                numMenor ++;
            } else{
                numIgual++;
             }

        }

        System.out.println("Los numeros mayores que 0 son " + numMayor + ", los numeros menores son " + numMenor + " y los iguales son " + numIgual);
    }
}
// Refactorizar sin for