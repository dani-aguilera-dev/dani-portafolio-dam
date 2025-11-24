import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio8 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.println("Introduce la longitud de el array.");   
        int[] array = new int[console.nextInt()];
        
        int longitud = 0;
        int[] almacen = new int[array.length];
        
        boolean duplicado = false;
        for(int i = 0; i <= array.length - 1; i++){
            System.out.println("Introduce el numero: ");
            array[i] = console.nextInt();
            int duplicados = 0;
            for (int j = 0; j < array.length; j ++){
                duplicado = array[j] == array[i];

                if (duplicado) {
                    duplicados ++;
                }
            }
            if (duplicados > 1) {
                
            } else{
                almacen[longitud] = array[i];
                longitud ++;
            }
        }
        
        int[] arraySin = new int[longitud];

        for (int i = 0; i <= arraySin.length - 1; i ++){

            arraySin[i] = almacen[i];
        }
        System.out.println(Arrays.toString(array));
        System.out.println(Arrays.toString(arraySin));
    }
}
