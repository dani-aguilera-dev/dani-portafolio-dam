package ud02;
import java.util.Scanner;

public class Ejercicio6 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        
        System.out.println("Este programa permite introducir 5 numeros y calcular su media aritmetica, mostrara los numeros que superen la media");
        System.out.println("Introduce el primer numero");
        int num1 = console.nextInt();
        System.out.println("Introduce el segundo numero");
        int num2 = console.nextInt();
        System.out.println("Introduce el tercer numero");
        int num3 = console.nextInt();
        System.out.println("Introduce el cuarto numero");
        int num4 = console.nextInt();
        System.out.println("Introduce el quinto numero");
        int num5 = console.nextInt();

        int mediaaritmetica = (num1 + num2 + num3 + num4 + num5) / 5;
   
        if (num1 > mediaaritmetica) {System.out.println("El numero " + num1 + " es mayor que la media"); }
        if (num2 > mediaaritmetica) {System.out.println("El numero " + num2 + " es mayor que la media"); }  
        if (num3 > mediaaritmetica) {System.out.println("El numero " + num3 + " es mayor que la nedia"); }
        if (num4 > mediaaritmetica) {System.out.println("El numero " + num4 + " es mayor que la media"); }
        if (num5 > mediaaritmetica) {System.out.println("El numero " + num5 + " es mayor que la media"); }
   
        System.out.println("La media de los numero es igual a " + mediaaritmetica);
        console.close();
    }





}
