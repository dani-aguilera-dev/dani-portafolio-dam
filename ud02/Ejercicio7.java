package ud02;

import java.util.Scanner;

public class Ejercicio7 {
    public static void main(String[] args) {

        Scanner console = new Scanner(System.in);
        System.out.println(
                "Este programa determina si los numero con su inicial son fin de semana o entre semana (L,M,X,J,V,S,D)");
        System.out.println("Indica una letra");
        char diaSemana = console.next().charAt(0);

        if (diaSemana == 'L' || diaSemana == 'M' || diaSemana == 'X' || diaSemana == 'J' || diaSemana == 'V') {
            System.out.println("El dia elegido es entre semana");
        } else if (diaSemana == 'S' || diaSemana == 'D') {
            System.out.println("El dia indicado es fin de semana");
        } else {
            System.out.println("El numero indicado no es valido");

        console.close();
        }
    }
}
