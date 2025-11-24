import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);        
        int[] numeros = new int[6];
        int[] almacen = new int[numeros.length];
        int longitud = 0;
        int[] lideres;
        int ubicacion = 0;
         boolean lider = false;
        for (int i = 0; i <= numeros.length - 1 ; i++){
            System.out.println("Introduce el numero: ");
            numeros[i] = console.nextInt();
        }

        for (int i = 0; i <= numeros.length - 1 ; i++){
            for (int j = i + 1; j <= numeros.length - 1; j ++){
                lider = numeros[i] > numeros[j];
            }
            if (lider) {
                    longitud ++;
                    almacen[ubicacion] = numeros[i];
                    ubicacion ++;
                }
            
        }
        lideres = new int[longitud];
        for (int i = 0; i < longitud; i++){
            lideres[i] = almacen[i];
        }
        System.out.println("Los numeros lideres son: " + Arrays.toString(lideres));
    }
}
