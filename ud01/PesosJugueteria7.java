package ud01;
//Una juguetería tiene mucho éxito en dos de sus productos: payasos y muñecas. 
//Suele hacer venta por correo y la empresa de logística les cobra por peso de cada paquete   
//así que deben calcular el peso de los payasos y muñecas que saldrán en cada paquete a demanda. Cada payaso pesa 112 g y cada muñeca 75 g. 
//Escribir un programa que lea el número de payasos y muñecas vendidos en el último pedido y calcule el peso total del paquete que será enviado.
import java.util.Scanner;

public class PesosJugueteria7 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        final int pesoPayaso = 112; // Peso de cada payaso (Gramos)
        final int pesoMunieca = 75; // Peso muñeca (Gramos)


        System.out.println("Introduzca el numero de muñecas");
        int numMunieca = console.nextInt();
        System.out.println("Introduzca el numero de Payasos");
        int numPayaso = console.nextInt();
        int pesoTotal = (numMunieca * pesoMunieca) + (numPayaso * pesoPayaso);
        float PesoKg = (float) pesoTotal / 1000;
        System.out.println("El peso total de todos los juguetes es de " + pesoTotal + " gramos");
        System.out.println("El peso total de todos los juguetes es de " + PesoKg + " kilos");
        System.out.println("El numero de payasos es de: " + numPayaso);
        System.out.println("El numero de muñecas es de: " + numMunieca);

    }
}
