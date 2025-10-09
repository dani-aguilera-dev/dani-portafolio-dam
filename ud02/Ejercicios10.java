package ud02;
import java.util.Scanner;
public class Ejercicios10 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.println("Introduzca su nota: ");
        double nota = console.nextDouble();
        System.out.println("Introduzca su edad: ");
        double edad = console.nextInt();
        System.out.println("Introduce tu genero M o F: ");
        char sexo = console.next().charAt(0);
        boolean aceptada = nota >=5 && edad >= 18 && sexo == 70;
        boolean posible = nota >=5 && edad >= 18 && sexo == 70;
      
        if (aceptada) {
            System.out.println("ACEPTADA");
        } else if (posible){
            System.out.println("POSIBLE");

        } else{
            System.out.println("NO ACEPTADA");
        }
        console.close();
        }
}
