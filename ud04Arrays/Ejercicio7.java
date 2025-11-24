import java.util.Arrays;
import java.util.Random;
import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {
         Scanner console = new Scanner(System.in);       
        
        System.out.println("Introduce el limite inferior de el vector");
        int inferior = console.nextInt();
        System.out.println("Introduce el limite superior del vector");
        int superior = console.nextInt();
        Random numero = new Random();
        int longitudRandom = numero.nextInt(inferior,superior + 1);

        
        int[] numeros = new int[longitudRandom];
       
        for (int i = 0; i <= longitudRandom -1; i++){
            System.out.println("Introduce el " + (i + 1) + "º numero");
            numeros[i] = console.nextInt();
        }
        System.out.println(Arrays.toString(numeros));
        Arrays.sort(numeros);
        System.out.println(Arrays.toString(numeros));

        console.close();
    }
}
