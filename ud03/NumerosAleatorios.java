package ud03;
import java.util.Random;
import java.util.Scanner;
public class NumerosAleatorios {
    
    public static void main(String[] args) {
        Random id = new  Random();
        int numero;
        int siguientenumero;
        int mayor = 0;
        int menor = 199;
        int sumatorio = 0;
        int media;
        for ( int i = 50; i > 0; i --){
            siguientenumero = id.nextInt(100) + 100; 
            
            if (siguientenumero >= mayor) {
                mayor = siguientenumero;
            }
            if (siguientenumero <= menor) {
                menor = siguientenumero;
            }
            sumatorio += siguientenumero;

            System.out.println(siguientenumero + " ");
        }
        media = sumatorio/50;
        System.out.println("La media es de " + media);
        System.out.println("El numero mayor es " + mayor);
        System.out.println("El numero menor es " + menor);
    }
}
