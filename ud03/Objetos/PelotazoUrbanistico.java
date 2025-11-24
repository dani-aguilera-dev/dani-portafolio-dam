package ud03.Objetos;


import java.math.BigInteger;
import java.util.Scanner;

public class PelotazoUrbanistico {
    public static void main(String[] args) {
    Scanner console = new Scanner(System.in);
        
      
        int casos = console.nextInt();
        
        for (int i = casos; i > 0 ; i-- ){
            
            BigInteger num1 = console.nextBigInteger();
            BigInteger num2 = console.nextBigInteger();
            BigInteger mcd = num1.gcd(num2) ;
            BigInteger resultado = num1.divide(mcd).multiply(num2.divide(mcd));
            System.out.println(resultado);
        }   
    }
}
