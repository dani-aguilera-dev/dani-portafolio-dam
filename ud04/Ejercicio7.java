package ud04;
import java.util.Scanner;;
public class Ejercicio7{
    public static void main(String[] args) {
        
          Scanner console = new Scanner(System.in);
        System.out.println(" Ingrese una cadena");
        String cadena = console.nextLine();

        String espaciosFuera = cadena.trim();
        int longitud2 = espaciosFuera.length();
        int contadorPalabras = 1;
        for (int i = 0; i< longitud2 ; i ++){
            char prueba = espaciosFuera.charAt(i);
            if (prueba == ' ') {
                contadorPalabras ++;
            }


        }
        System.out.println(contadorPalabras);
    }

}
