import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        char[] lista = new char[20];

        int[] localizacion = new int[20];
        
        int contador = 0;
        int index = 0;
        for (int i = 0; i < lista.length; i++){
            lista[i] = console.next().charAt(0);
            if (lista[i] == 'a') {
                contador ++;
                localizacion[index] = i;
                index ++;
            }
               
        }
        int[] localizacionFinal = new int[contador];
        localizacionFinal = Arrays.copyOfRange(localizacion, 0, contador );

        System.out.println("Hay un total de: " + contador + " y estan en las posiciones: " + Arrays.toString(localizacionFinal));
    }
}
