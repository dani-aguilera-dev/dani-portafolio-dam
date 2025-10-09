package ud01;
import java.util.Scanner;


//Este progrqama mide el imc
public class CalculadoraIMC3 {
  
   
    
    
    //Este es el punto de entrada del programa 
    public static void main(String[] args) {
   
        // Definimos una nueva entrada de datos //
    Scanner consola = new Scanner(System.in);
   
        //--- 1 Decclaracion de variables ---

    // Se crean tres variables para almacenar numeros decimales 
    double altura;//altura (en Metros )
    double peso;  //peso (en KG)
    double imc; //El imc de la  persona 

    // --- Calculo del imc ---
    System.out.println("Introduzca su altura (Metros)");
    altura = consola.nextDouble();
    System.out.println("Introduzca su peso (KG)");
    peso = consola.nextDouble();
        
    imc = peso / (altura * altura );

    imc = Math.round(imc * 100);
    System.out.printf("Su IMC es igual a: " + imc / 100 );
    
    consola.close();
    }

 
}
