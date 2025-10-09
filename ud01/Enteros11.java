package ud01;

import java.util.Scanner;

public class Enteros11 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);

        System.out.println("Introduzca un numero entero a calcular 0/4: ");
        int num1 = console.nextInt();
        
        System.out.println("Introduzca un numero entero a calcular 1/4: ");
        int num2 = console.nextInt();
        
        System.out.println("Introduzca un numero entero a calcular 2/4: ");
        int num3 = console.nextInt();
        
        System.out.println("Introduzca un numero entero a calcular 3/4: ");
        int num4 = console.nextInt();
        

        int producto = num1 * num2 * num3 * num4;
        int suma = num1 + num2 + num3 + num4;
        int mediaAritmetica = suma / 4;

        System.out.println("El producto de los cuatro numeros es igual a: " + producto );
        System.out.println("La suma de todos los numeros es igual a: " + suma);
        System.out.println("La media aritmetica de todos los numeros es igual a: " + mediaAritmetica);



    }


}
