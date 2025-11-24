import java.util.Arrays;
import java.util.Scanner;

public class MiVector {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        System.out.println("Introduce los 5 elementos enteros: ");
        
        int[] arrays = new int[5];
        int numeros = 1;
        int nuevo;

        for (int i = 0; i < arrays.length; i++) {
            arrays[i] = console.nextInt();
        }
        
        Arrays.setAll(arrays, i -> arrays[i]  * 3);
        System.out.println(Arrays.toString(arrays));

    }
}
