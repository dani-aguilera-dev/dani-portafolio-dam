import java.util.Arrays;
import java.util.Scanner;

public class EJemploArrays {
    public static void main (String[] args){
        int[] numeros = new int[10];
        Arrays.fill(numeros,5);
        System.out.println("Array despues de fill(): " + Arrays.toString(numeros));
        
        int[] numeroDesordenados = {9, 3, 5,2 ,8 ,6 ,1 ,7 ,10 ,4};
        Arrays.sort(numeroDesordenados);
        System.out.println("Array despues de sort(): " + Arrays.toString(numeroDesordenados));
        
        
    }
}