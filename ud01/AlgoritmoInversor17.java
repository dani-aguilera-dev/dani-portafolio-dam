package ud01;

import java.util.Scanner;

public class AlgoritmoInversor17 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        int resto,invertido = 0,numero;
        System.out.println("Introduce un numero de dos cifras");
        
        numero = consol213e.nextInt();
        
        
        while (numero > 0) {
            resto = numero % 10;
            invertido = invertido * 10 + resto;
            numero /= 10;
        }
        System.out.println("Numeros invertidos: "+ invertido ); 
        console.close();
    }
}
