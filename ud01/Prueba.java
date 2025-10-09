import java.util.*;



public class Prueba {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Introduce el primer numero a dividir entre el 15");
        int numero = entrada.nextInt();
        
        entrada.nextLine();
        
        System.out.println("La frase introducida es: ");
        String frasePrueba = entrada.nextLine();
       

       int numero2 = 15;
       float resultado = (float) numero2 / numero;
        
       System.out.println(resultado);
        System.out.println(frasePrueba);
    }
}   
