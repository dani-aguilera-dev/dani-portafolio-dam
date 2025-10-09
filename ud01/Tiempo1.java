public class Tiempo1 {
        public static void main(String[] args) {
            int segundos = 367;

            int minutos = segundos / 60;
            int segundosRestantes = segundos % 60;

            System.out.println(segundos + " segundos son " + minutos +
            " minutos y " + segundosRestantes + " segundos");
            System.out.println(++segundos);
            System.out.println(5/2.0);
        }
     
}