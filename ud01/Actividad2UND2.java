package ud01;

import java.util.Scanner;

public class Actividad2UND2 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        System.out.println("Introduzca su edad: ");
        int edad = console.nextInt();

        if (edad < 18) {
            System.out.println("Usted es menor de edad");
            
        } else {
            System.out.println("Usted es menor de edad");


        }
        System.out.println("Hasta la proxima");
        console.close();
    }

}
