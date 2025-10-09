public class VariablesTiposPrimitivos {
    public static void main(String[] args) {
        // Consstante valor que no se puede cambiar 
        final int VELOCIDAD_LUZ = 299_792_459; // en metros por segundo

        //tipos enteros
        byte edad =30;      // 8 bits 
        short anio = 2018;  // 16 bits
        int id = 1234;      // 32 bits
        long horaMilisegundos = 777_224_349;  // 64 bits

        //Tipos con decimales
        
        float estatura = 1.80F;         // 32 bits, se añade F para que sea float 
        double resultado = 932.4569872; //64 bits, por defecto double

        // Mostrar valores por pantalla 
        System.out.println("Velocidad de la luz: " + VELOCIDAD_LUZ);
        System.out.println("Edad: " + edad);
        System.out.println("Año: " + anio);
        System.out.println("ID: " + id);
        System.out.println("Hora en milisegundos: " + horaMilisegundos);
        System.out.println("Estatura: " + estatura);
        System.out.println("Resultado: " + resultado);

        //Booleano y caracter 
        boolean esCierto = false;    //True or False
        char letra = 'A';

        System.out.println("Es cierto: " + esCierto);
        System.out.println("Letra: " + letra);
    }


}