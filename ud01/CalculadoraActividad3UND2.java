package ud01;

import java.util.Scanner;

import java.util.Scanner;
public class CalculadoraActividad3UND2 {

        public static void main(String[] args) {
            
                Scanner console = new Scanner(System.in); 


                System.out.println("Introduce el numero 1");
                int num1 = console.nextInt();
                System.out.println("Introduce el numero 2");
                int num2 = console.nextInt();
                System.out.println("Introduce el signo");
                char signo = console.next().charAt(0);
                int operacion; 

                if (signo == '+') {

                    operacion = num1 + num2;
                    
                    
                }else if (signo == '-'){


                    operacion = num1 - num2;
                    
                }else if (signo == '/'){

                    operacion = num1 / num2;
                    
                }else if (signo == '*'){
                    operacion = num1 * num2;
                    
                 }else {

                    operacion = num1 % num2;
                 }


            System.out.println("La operacion es igual a " + operacion);

            console.close();

        }
}
