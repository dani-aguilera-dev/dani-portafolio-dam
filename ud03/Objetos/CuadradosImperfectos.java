package ud03.Objetos;
import java.math.BigInteger;
import java.util.Scanner;

public class CuadradosImperfectos {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
       while (console.hasNext()) {
            
        String decimal = console.nextLine();
        BigInteger bgDecimal = new BigInteger(decimal);
        String hexadecimal = bgDecimal.toString(16);
        int longitud = hexadecimal.length();
        char caracter = hexadecimal.charAt(longitud - 1);

        if ( caracter == '0' || caracter == '1' || caracter == '4' || caracter == '9') {
            System.out.println("NO SE");
        } else {
            System.out.println("IMPERFECTO");
        }




        }
    }
}
