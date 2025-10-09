package ud01;
import java.util.Scanner;
public class Ejercicio11 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);

        System.out.println("Introduce el primer numero: ");
        int num1 = console.nextInt();
        System.out.println("Introduce el segundo numero: ");
        int num2 = console.nextInt();
        System.out.println("Introduce el tercer numero: ");
        int num3 = console.nextInt();


        if (num1 > num2 && num2> num3 ) {
                System.out.println("Los numeros ordenados son: " + num1 + " "+ num2  + " "+ num3);
        }else if (num1 > num2 && num2 < num3 && num3 < num1 ) {
                System.out.println("Los numeros ordenados son: " + num1 + " " + num3 + " " + num2);
        }else if (num2 > num1 && num1 > num3 ) {
                System.out.println("Los numeros ordenados son: " + num2 + " " + num1 + " " +num3);
        }else if (num2 > num1 && num1 < num3 && num3 < num2) {
                System.out.println("Los numeros ordenados son: " + num2 + " " + num3 + " " + num1);
        }else if (num3 > num2 && num2> num1 ) {
                System.out.println("Los numeros ordenados son: " + num3 + " " + num2 + " " + num1);
        }else if (num3 > num2 && num2 < num1 && num1 < num3) {
                System.out.println("Los numeros ordenados son: " + num3 + " " + num1 + " " + num2);
        }else if (num1 == num2 && num3 > num1) {
            
            System.out.println("El primer numero y el segundo son iguales");
            System.out.println("Los numeros ordenados son: " + num3 + " " + num1 + " " + num2);
        }else if (num1 == num2 && num3 < num1) {
            
            System.out.println("El primer numero y el segundo son iguales");
            System.out.println("Los numeros ordenados son: " + num2 + " " + num1 + " " + num3);
        }else if (num1 == num3 && num2 > num1) {
            
            System.out.println("El primer numero y el tercero son iguales");
            System.out.println("Los numeros ordenados son: " + num2 + " " + num1 + " " + num3);

        }else if (num1 == num3 && num2 < num1) {
            
            System.out.println("El primer numero y el tercer numero son iguales");
            System.out.println("Los numeros ordenados son: " + num1 + " " + num3 + " " + num2);
        System.out.println("Fin  del programa");
        console.close();
        } else if (num2 == num3 && num3 < num1) {
            
            System.out.println("El tercer numero y el segundo son iguales");
            System.out.println("Los numeros ordenados son: " + num1 + " " + num3 + " " + num2);
        } else if (num2 == num3 && num3 > num1) {
            
            System.out.println("El tercer numero y el segundo son iguales");
            System.out.println("Los numeros ordenados son: " + num3 + " " + num2 + " " + num1);
        }
    
    
    }

}
