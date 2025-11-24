import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;

public class VectorEnteros {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        System.out.println("Introduce el tamaño de la lista: ");
        int index = console.nextInt();

        int[] lista = new int[index];
        
        int nuevo;
        int contador = 1;
        int suma = 0;
        int mayor = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        
        for (int i : lista) {
            System.out.println("Introduce el " + contador + "º dato entero ");
            nuevo = console.nextInt();
            if ( nuevo > mayor) {

                mayor = nuevo;
            }
            if (menor > nuevo) {
                
                menor = nuevo;
            }
            lista[i] = nuevo;
            contador++;
            if (nuevo %2 == 0) {
                suma += nuevo;    
            }
        }
        System.out.println("El mayor es igual a: " + mayor + " y el menor " + menor + " y la suma de los pares es igual a " + suma);
    }
}
