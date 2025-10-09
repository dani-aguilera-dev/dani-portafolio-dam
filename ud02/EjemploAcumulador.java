package ud02;

import java.util.Scanner;

public class EjemploAcumulador {

    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int ahorroTotal = 0;
        int limite = 100;



        while (ahorroTotal <= limite) {
            
            System.out.println("Cuanto has ahorrado este mes ?: ");
            int ahorroMensual = sc.nextInt();
            ahorroTotal += ahorroMensual;
            System.out.println("Total acumulado es igual a " + ahorroTotal);

        } 

        System.out.println("Objetivo alcanzado");

    }


}
