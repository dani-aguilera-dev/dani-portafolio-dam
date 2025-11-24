package ud04;
import java.util.Scanner;
public class ejercicio9 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        System.out.println(" Ingrese una cadena");
        String cadena = console.nextLine();
        String invertido = " ";
        
    
        int longitud = cadena.length();
        int contadorPalabras = 1;
        for (int i = longitud-1 ; i >= 0 ; i --){
            char reves = cadena.charAt(i);
            invertido += reves;
        }
        

        
        System.out.println(invertido);


    }
}
