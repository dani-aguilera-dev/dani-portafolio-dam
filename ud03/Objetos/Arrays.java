package ud03.Objetos;


import java.util.Scanner;

public class Arrays {
    public static void main(String[] args) {
        

        Scanner console = new Scanner(System.in); 

        console.useDelimiter("-");

        String cad1 = "Hola";
        cad1 = cad1 + " mundo";
        cad1 = cad1.concat(" como estas");
        System.out.println("Concanetacion: " + cad1);


        String cad2 = "Hola";
        String cad3 = "hola";
        System.out.println("Comparacion con equals: " + cad2.equals(cad3));

        String cad4 = "Programacion";
        System.out.println("Caracter en indice 3: " + cad4.charAt(3));

        String cad5 = "Hola";
        System.out.println("Longitud de '" + cad5 + "': " + cad5.length());

        String cad6 = "  espacios  ";
        System.out.println("Antes de trin: '" + cad6 + "' longitud: " + cad6.length() );

        String cad7 = "hola";
        String cad8 = "HOLA";
        System.out.println("Comparacion alfabetica: " + cad7.compareTo(cad8));


        int cmp = cad7.compareToIgnoreCase(cad8);
        System.out.println("Comparacion alfabetica ignorando mayusculas: " + cmp);

    }
}
