import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        int[] lista = new int[10];

        for (int i = 9; i >= 0; i --){
            System.out.println("Introduzca un numero : ");
            lista[i] = console.nextInt();
        }
        System.out.println(Arrays.toString(lista));
    }
}
