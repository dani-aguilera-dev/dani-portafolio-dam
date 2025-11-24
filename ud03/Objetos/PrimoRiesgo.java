package ud03.Objetos;

import java.math.BigInteger;
import java.util.Scanner;

public class PrimoRiesgo {
    public static void main(String[] args) {
         

        Scanner console = new Scanner(System.in);
        
        int casos = console.nextInt();
    
        for (int i = 0; i < casos; i ++){

            String entrada = console.next();
            int longitudCadena = entrada.length() ;
        
            int suma = 0;
            for ( int j = 0 ; j < longitudCadena ; j++){
                char c = entrada.charAt(j);
                int codigo = c;
                suma += codigo;
            }

            for (int h = suma -1; h >= 2; h -- ){
                BigInteger bg  = BigInteger.valueOf(h);
                boolean primo = bg.isProbablePrime(10);

                if (primo) {
                    System.out.println(bg);
                    break;
                } 
            }
        
        }   
    }
}
