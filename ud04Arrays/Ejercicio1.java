import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio1 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        System.out.println("Introduce la longitud de la lista:");
        int[] listaNegativos = new int[console.nextInt()];
        
        
        for (int i = 0; i < listaNegativos.length; i ++){
            System.out.println("Introduce el numero: ");
            do{
                listaNegativos[i]  = console.nextInt();
                if (listaNegativos[i] > 0) {
                    System.out.print("Introduce nuevamente el numero: ");
                }
            } while (listaNegativos[i] > 0);
        }

        System.out.println(Arrays.toString(listaNegativos));
    }
}
