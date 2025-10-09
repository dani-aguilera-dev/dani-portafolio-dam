package ud02;
import java.util.Scanner;
public class Ejemplos {
    public static void main(String[] args) {
        
        Scanner src = new Scanner(System.in); 


        System.out.println("Introduce el numero");
        int x = src.nextInt();

        String resultado;
        if (x > 0){


            resultado = "Positivo";
        } else {


            resultado = "Negativo";
        }


        System.out.println("El numero " + x + " es " +  resultado + " ( usando ternario"); 

        resultado = (x > 0) ? "Positivo" : "Negativo";
        System.out.println("Es " + resultado);

    }
}
