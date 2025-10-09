package ud02;
import java.util.Scanner;
public class Ejercicio8 {
    public static void main(String[] args) {
    
    Scanner console = new Scanner(System.in);
    System.out.println("Introduce el usuario: ");
    String usuario = console.nextLine();
    System.out.println("Introduce la contraseña: ");
    String contraseña = console.nextLine();
    
    if (usuario.equals("pepe") && contraseña.equals("1234")) {

        System.out.println("Has entrado en un sistema.");
        
    } else {

        System.out.println("Error 67 no se ha encontrado el usuario.");

    }
        System.out.println("Fin del programa. ");
    
    console.close();
    }
}
