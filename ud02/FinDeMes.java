package ud02;
import java.util.Scanner;
public class FinDeMes {
    public static void main(String[] args) {
    
        Scanner console = new Scanner(System.in);


        int casos = console.nextInt();
            
        for (int i = 0; i < casos; i++){

            int s = console.nextInt();
            int c = console.nextInt();
            
            boolean positivo = s + c >=0;

            if (positivo) {
                System.out.println("SI");
            } else {
                System.out.println("NO");

            }

        }
     }    
}
