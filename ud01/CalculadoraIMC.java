package src;
//Este progrqama mide el IMC
public class CalculadoraIMC {
    //Este es el punto de entrada del programa 
    public static void main(String[] args) {
    //--- 1 Decclaracion de variables ---
    // Se crean tres variables para almacenar numeros decimales 
    double altura;//altura (en pulgadas )
    double peso;  //peso (en libras)
    double imc; //El IMC de la  persona 
    // --- Calculo del IMC ---
    altura=70;
    peso=195;

    imc= peso / (altura * altura );

    System.out.println("El IMC es " +  imc);
    }

}
