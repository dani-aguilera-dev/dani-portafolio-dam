package src;
//Este progrqama mide el imc
public class CalculadoraIMC2 {
    //Este es el punto de entrada del programa 
    public static void main(String[] args) {
    //--- 1 Decclaracion de variables ---

    // Se crean tres variables para almacenar numeros decimales 
    double altura;//altura (en pulgadas )
    double peso;  //peso (en libras)
    double imc; //El imc de la  persona 

    // --- Calculo del imc ---
    altura=70F;
    peso=195F;
        
    imc = peso / (altura * altura ) * 703F;

    System.out.println("El imc anterior es " +  imc);
        
        peso = 180; // Nuevo peso en libras

        // Reclacula el peso nuevo 
        imc = peso / (altura * altura) * 703;

        //Mostrar el resultado nuevo del imc
        System.out.printf("El nuevo imc es igual a: ");
        System.out.printf("%.1f",imc);
        System.out.println(" ");
    }

 
}
