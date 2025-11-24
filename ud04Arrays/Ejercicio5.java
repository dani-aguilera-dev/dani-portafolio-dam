import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio5 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);        
        int[] numeros = new int[5];
        int[] vectores = new int[10];
        boolean repetido;
        int posicion;

        
            for (int i = numeros.length - 1; i >= 0 ; i--){
                do{    
                    System.out.println("Introduce numeros: ");
                    numeros[i] = console.nextInt();
                    if (numeros[i] < 0){
                        System.out.println("El numero es negativo introduce un numero positivo: ");
                    }
                }while(numeros[i] < 0);
            }
        
        for (int i = numeros.length - 1  ; i >= 0 ; i--){
            int repetidos;
            do {
                do{
                    System.out.println("Introduce la posicion del numero  " + numeros[i] + " :" );
                    posicion = console.nextInt();
                    if (posicion > 10) {
                        System.out.println("Escribe una posicion del 1 al 10");
                    }
                    if (posicion < 1 ) {
                        System.out.println("Escribe un numero mayor que cero porfa ");
                    }
                } while(posicion < 1 || posicion > 10);
                
                repetidos = 0;
                for(int j = numeros.length -1; j >= 0; j--){
                    repetido = vectores[posicion - 1] != 0;
                    if (repetido){
                        repetidos++;
                        
                    } 
                }
            }while (repetidos >= 1);
            vectores[posicion -1] = numeros[i];
        }
        System.out.println(Arrays.toString(vectores));
        console.close();
    }
}