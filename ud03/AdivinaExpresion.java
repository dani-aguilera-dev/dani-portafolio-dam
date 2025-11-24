package ud03;
import java.util.Random;
import java.util.Scanner;;
public class AdivinaExpresion {
    public static void main(String[] args) {
        
        Random id = new Random();
        Scanner console = new Scanner(System.in);
        int indicador = id.nextInt(4) + 1;
        char signo = '+';
        int num1 = id.nextInt(5) + 1;
        int num2 = id.nextInt(5) + 1;
        int resultado = 0;
        int respuestaUsuario;

        switch (indicador){
            case 1: signo = '+';
                    resultado = num1 + num2;
                    break;
            case 2: signo = '-';
                    resultado = num1 - num2;
                    break;
            case 3: signo = '*';
                    resultado = num1 * num2;
                    break;
            case 4: signo = '/';
                    resultado = num1 / num2;
                    break;
        }
        System.out.println(resultado);
        
        do {
            System.out.print("Resuelve " + num1 + signo + num2 + " ");
            respuestaUsuario = console.nextInt();

            if (respuestaUsuario != resultado) {
                System.out.println("Respuesta incorrecta");
            }
        } while (respuestaUsuario != resultado);
        System.out.println("Respuesta correcta");
    }   
}
