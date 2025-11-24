import java.util.Scanner;

public class NotasObjetosAlumno {
    public static void main(String[] args) {
        
        int alumnos = 0; 
        Alumno[] vectorAlumnos;
        double suma = 0; 


        Scanner console  = new Scanner(System.in);
        System.out.println("Cuantos alumnos hay en clase) ");
        alumnos = console.nextInt();
        vectorAlumnos = new Alumno[alumnos];

        for (int i = 0; i < vectorAlumnos.length; i++) {

            console.nextLine();
            System.out.print("Dime el nombre del alumno : ");
            String nombre = console.nextLine();
            System.out.print("Dime la nota del alumno : " + nombre + ": ");
            double nota = console.nextDouble();

            Alumno alumno = new Alumno(nombre);
            alumno.setNota(nota);
            vectorAlumnos[i] = alumno;
            suma += nota;
        }
        System.out.println("La media de la clase es: " + suma/vectorAlumnos.length);
        console.close();
    }
}
