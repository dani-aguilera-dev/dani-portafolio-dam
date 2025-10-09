package ud02;
import java.util.Scanner;;
public class ejercicio4 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);



        System.out.print("Introduce el numero de caracteres: ");
        int numeroVocales = 0;
        int indicadorVocales = 0;
         
        int numeroConsonantes = 0;
        int indicadorConsonantes = 0;
        for (int num = console.nextInt();num > 0;num -- ) {
            System.out.println("Introduzca un caracter (MAYUSCULA): ");
            char caracter = console.next().charAt(0);

            if (caracter == 'A' || caracter == 'E' || caracter == 'I' || caracter == 'O' || caracter == 'U') {
               numeroVocales ++;

            } else if (caracter != 'A' || caracter != 'E' || caracter != 'I' || caracter != 'O' || caracter != 'U') {
                
                numeroConsonantes ++;
             } else if (caracter == (char) 32) {
                System.out.println("Programa finalizado.");
                return;
             } else {
                System.out.println("Caracter no valido");
             }


             
             while (numeroVocales > 0) {
                indicadorVocales ++;
                System.out.println("Es la vocal numero " + indicadorVocales + " .");
                numeroVocales --;
            } 
            while (numeroConsonantes > 0) {
                 indicadorConsonantes ++;
                  System.out.println("Es la consonante numero " + indicadorConsonantes + " .");
                 numeroConsonantes --;
            }
        }
        
        

    }
}
// REfac