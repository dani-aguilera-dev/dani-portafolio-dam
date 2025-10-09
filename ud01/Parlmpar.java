public class Parlmpar {
        public static void main(String[] args) {
            int numero = 32;
            boolean indicadorParImpar = numero%2 == 1;
            String resultado = indicadorParImpar? " El numero " + numero + " es impar " : "El numero " + numero + " es par";
            System.out.println(resultado);
        }
    
}