package ud03;

import java.util.Random;

public class Generador {
 public static void main(String[] args) {
    
        String contraseña = " ";    
        Random id = new Random();
        System.out.println("La contraseña es igual a:");
        char mayuscula = (char) (id.nextInt(26) + 'A');
        contraseña += mayuscula;
        System.err.print(mayuscula);
        char minuscula;
        
        for (int i = 6; i > 0 ; i--){
            minuscula = (char) (id.nextInt(26) + 'a');
            System.err.print(minuscula);
            contraseña += minuscula;
        }
        
        int numero = id.nextInt(9);
        
        contraseña+= numero;
        System.out.println(numero + "   ");
        System.out.println(contraseña);


    }
}
