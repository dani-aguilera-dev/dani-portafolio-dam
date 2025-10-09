package ud02;
import java.util.Scanner;
public class Ejercicio15 {
    public static void main(String[] args) {
        

        Scanner console = new Scanner(System.in);
        System.out.println("Introduzca el precio del kilo de uvas $: ");
        double preciouvas = console.nextDouble();
        System.out.println("Introduce el peso total de uvas: ");
        double pesouvas = console.nextDouble();
        System.out.println("Introduce el numero de kilos que son tipo A");
        double kilosA = console.nextInt();
        if (kilosA > pesouvas) {
            System.out.println("No puede haber mas kilos del tipo A que totales");
            
        }
        double kilosB = pesouvas - kilosA;
        System.out.println("Introduce el numero de kilos que son tipo A tamaño 1 ");
        double kilosA1 = console.nextDouble();
        if (kilosA1 > kilosA) {
            System.out.println("No puede haber mas kilos del tipo A1 que totales A");
            return;
        }
        double kilosA2 = kilosA - kilosA1;
        if (kilosA1 + kilosA2 != kilosA) {
            System.out.println("No se han introducido todos los kilos A o se han introducido en exceso");
            return;
        }
        System.out.println("Introduce el numero de kilos de tipo B que son tamaño 1");
        double kilosB1 = console.nextDouble();
        if (kilosB1 > kilosB) {
            System.out.println("No puede haber mas kilos del tipo B1 que totales B");
            return;
        }
        double kilosB2 = kilosB - kilosB1;
         if (kilosB1 + kilosB2 != kilosB) {
            System.out.println("No se han introducido todos los kilos A o se han introducido en exceso");
            return;
        }
        

        double AgregadoA1 = 0.20;
        double AgregadoA2 = 0.30;
        double RebajadoB1 = 0.30;
        double RebajadoB2 = 0.50;
        double beneficioFinal = 0;
    
        if (kilosA1 > 0) {
            beneficioFinal += kilosA1 * (preciouvas + AgregadoA1);
        } else{

           beneficioFinal = beneficioFinal + 0;
        }
        if (kilosA2 > 0) {
            beneficioFinal += kilosA2 * (preciouvas + AgregadoA2);
        } else{

           beneficioFinal = beneficioFinal + 0;
        }
        if (kilosB1 > 0) {
            beneficioFinal += kilosB1 * (preciouvas - RebajadoB1);
        } else{

           beneficioFinal = beneficioFinal + 0;
        } if (kilosB2 > 0) {
            beneficioFinal += kilosB2 * (preciouvas - RebajadoB2);
        } else{

           beneficioFinal = beneficioFinal + 0;
        }


        System.out.println("El beneficio final es igual a: " + beneficioFinal);
        console.close();

        
        
    }
}
// REestructurar 