package ud03;
import java.math.BigInteger;

public class PruebaFactorialBigInteguer {
    public static void main(String[] args) {
        
        BigInteger result = BigInteger.ONE;
       
        for (int i = 2; i<= 50; i++ ) {
            BigInteger p = new BigInteger(i+"");
            result = result.multiply(p);
        }
        System.out.println(result);
        
    
    
    }
}
