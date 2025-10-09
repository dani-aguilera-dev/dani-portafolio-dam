package ud02;
import java.util.Scanner;


public class ejercicio16 {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        System.out.println("Introduce el numero de alumnos");
        int numeroAlumnos = console.nextInt();

        double precioPorAlumno = 0;
        double Resto = precioPorAlumno - (int)precioPorAlumno;
        double precioTotal = precioPorAlumno * numeroAlumnos;
         
        if (numeroAlumnos >= 100) {
            precioPorAlumno = 65;
            System.out.println("El coste por cabeza es de " + precioPorAlumno + " y el coste total es de " + precioPorAlumno * numeroAlumnos );
        } else if (numeroAlumnos < 100 && numeroAlumnos >= 50) {
            precioPorAlumno = 70;
            System.out.println("El coste por cabeza es de " + precioPorAlumno + " y el coste total es de " + precioPorAlumno * numeroAlumnos );
        } else if (numeroAlumnos < 50 && numeroAlumnos >= 30) {
            precioPorAlumno = 95;
            System.out.println("El coste por cabeza es de " + precioPorAlumno + " y el coste total es de " + precioPorAlumno * numeroAlumnos );
        } else if (numeroAlumnos < 30) {
            precioPorAlumno = 4000  / numeroAlumnos;
            System.out.println("El coste por cabeza es de " + precioPorAlumno + " y el coste total es de 4000" );
        }
    
        
    }
}
