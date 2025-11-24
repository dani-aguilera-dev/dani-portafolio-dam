package ud03.Objetos;
import java.math.BigInteger;

public class PruebaBigInteger {
    public static void main(String[] args) {
        
        BigInteger num1 = new BigInteger("123456789012345678901234567890");
        BigInteger num2 = new BigInteger("987654321098765432109876543210");

        BigInteger suma = num1.add(num2);  // Fixed variable name
        BigInteger resta = num1.subtract(num2);
        BigInteger absoluta = resta.abs();
        // Fixed: pow() takes int, not BigInteger
        BigInteger potencia = num1.pow(3); // Using a reasonable exponent
        BigInteger mayor = num1.max(num2);
        BigInteger producto = num1.multiply(num2);
        String binario2 = num2.toString(2);

        System.out.println("La resta es igual a " + resta);
        System.out.println("La suma de los numeros es igual " + suma);
        System.out.println("El producto de los dos numeros es igual a " + producto);
        System.out.println("El valor absoluto de la resta es: " + absoluta);
        System.out.println("El número mayor es: " + mayor);
        System.out.println("num1 elevado a la 3 es: " + potencia);
        System.out.println("num2 en binario: " + binario2);
    }
}