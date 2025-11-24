import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Ejercicio2 {
    public static void main(String[] args) {
        
        System.out.println("Introduce la extension de la lista: ");
        Scanner console =new Scanner(System.in);
        Random rd = new Random();

        int longitud = console.nextInt();
        int[] lista = new int[longitud];
        int suma = 0;
        int producto = 1;

        for (int i = 0; i < lista.length; i ++){
            
            lista[i] = rd.nextInt(10) + 1;
            suma += lista[i];
            producto *= lista[i];
        }


        System.out.println(Arrays.toString(lista));
        System.out.println("La suma es igual a: " + suma);
        System.out.println("El producto es igual: " + producto);
    }
}
