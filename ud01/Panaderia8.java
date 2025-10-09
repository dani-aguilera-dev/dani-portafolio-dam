package ud01;
import java.util.Scanner; 

//Una panadería vende barras de pan a 3.49€ cada una. 
//El pan que no es de el día tiene un descuento del 60%. Escribir un programa que comience leyendo el número de barras vendidas que no son del día. 
//Después el programa debe mostrar el precio habitual de una barra de pan, el descuento que se le hace por no ser fresca y el coste final total.



public class Panaderia8 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in); 

        double precioBarraFresca = 3.49;
        double precioBarraVieja2 = precioBarraFresca * 60 / 100;
        double precioBarraVieja = precioBarraFresca - precioBarraVieja2;

        System.out.println("Introduce el numero de barras frescas: ");
        int numeroBarrasFrescas = console.nextInt();
        
        System.out.println("Introduce el numero de barras viejas:  ");
        int numeroBarrasViejas = console.nextInt();

        double panViejoTotal = precioBarraVieja * numeroBarrasViejas;

        double panFrescoTotal = precioBarraFresca * numeroBarrasFrescas; 

        double totalPan = panFrescoTotal + panViejoTotal;
        System.out.println("El precio de una barra fresca es de " + precioBarraFresca + " una barra que no es del dia es de " + precioBarraVieja );
        System.out.println("El precio total de las barras frescas es de " + panFrescoTotal + " y el precio total de el pan del almacen  que no es del dia es igual a " + panViejoTotal);

        console.close();
        
    }
}
