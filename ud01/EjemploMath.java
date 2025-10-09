package ud01;

public class EjemploMath {
    public static void main(String[] args) {
        

        int negativo = -15;
        int absoluto = Math.abs(negativo);
        System.out.println("abs(-15) = " + absoluto);


        double aleatorio = 5 + (Math.random() * (10 - 5));
        System.out.println("Numero aleatorio entre 5 y 10: " + aleatorio);

        int a = 12;
        int b = 8; 
        System.out.println("max(12,8) = " + Math.max(a, b));


        double raiz = Math.sqrt(81);
        System.out.println("sqrt(81) = " + raiz);
        
        
        double potencia = Math.pow(2,5);
        System.out.println("pow(2,5) = " + potencia);


        double valor1 = 7.3;
        System.out.println("ceil(7.3) = " + Math.ceil(valor1));

        double valor2 = 7.9;
        System.out.println("floor(7.9) = " + Math.floor((valor2)));
    }
}
