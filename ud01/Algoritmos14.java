package ud01;
import java.util.Scanner;
public class Algoritmos14 {
        public static void main(String[] args) {
            
            Scanner console = new Scanner(System.in);
            
            System.out.println("Introduzca su nota de su primera calificacion del 1º parcial: ");
            double primerTrimestre = console.nextDouble();
            System.out.println("Introduzca su nota de su primera calificacion del 2º parcial: ");
            double segundoTrimestre = console.nextDouble();
            System.out.println("Introduzca su nota de su primera calificacion del 3º parcial: ");
            double tercerTrimestre = console.nextDouble();
            System.out.println("Introduzca su nota del examen final: ");
            double notaExamenFinal = console.nextDouble();
            System.out.println("Introduce la nota del trabajo final: ");
            double notaTrabajoFinal = console.nextDouble();



            double promedioParcial = (primerTrimestre + segundoTrimestre + tercerTrimestre) /3;
            double porcentajeNotaParciales = promedioParcial * 0.55;
            double examenFinalPorcentaje = notaExamenFinal * 0.3;
            double trabajoFinalPorcentaje = notaTrabajoFinal * 0.15;
            double notaFinal = porcentajeNotaParciales + trabajoFinalPorcentaje + examenFinalPorcentaje;
            System.out.println("Su nota final es de " + notaFinal + "sobre diez.");

            console.close();


        }
}
