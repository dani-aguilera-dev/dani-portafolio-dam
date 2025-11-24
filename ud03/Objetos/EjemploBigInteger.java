package Objetos;
import java.math.BigInteger;

public class EjemploBigInteger {
    public static void main(String[] args) {
        
        BigInteger base = new BigInteger("123456789");

        int exponente = 20;

        int n = 50;
        BigInteger resultado = BigInteger.ONE;

        for (int i = 2; i <= n ; i++){



        }

        BigInteger resultado = base.pow(exponente);

        System.out.println(base + " ^ " + exponente + " = " + resultado);


    }
}