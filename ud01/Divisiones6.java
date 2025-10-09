
// Escribe un programa que pida al usuario dos números enteros y muestre por pantalla:
// “<n> entre <m> da un c <c> y un r <r>” donde <n> y <m> son los números introducidos
//  por el usuario, y <c> y <r> son el c y el r de la división entera respectivamente.


import java.util.Scanner;
public class 6Divisiones {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        
        System.out.printf("Introduce el numero a dividir: ");
        int n =  console.nextInt();
        System.out.printf("Introduce el numero al que dividirlo: ");
        int m =  console.nextInt();

    int c = n / m;
    int r = n % m;
    
        System.out.printf(n + " entre " + m + " da un c " + c + " y un r " + r );

        console.close();
    }
}
