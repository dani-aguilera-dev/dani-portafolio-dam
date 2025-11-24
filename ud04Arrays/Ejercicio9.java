import java.math.BigInteger;
import java.util.Arrays;
import java.util.Scanner;

public class Ejercicio9 {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        String[] opciones;
        opciones = new String[] {"Contar","Modificar","Eliminar","Insertar","Mostrar","Terminar"};
        
        String[] array;
        System.out.println("Introduce la longitud de el arrays: ");
        int longitud = console.nextInt();
        
        console.nextLine();
        array = new String[longitud];

        for (int i = 0; i <= array.length - 1; i ++){
            System.out.println("Introduce la " + (i+1) + "º palabra: ");
            array[i] = console.nextLine();
        }
        
        String respuesta = "";

        do{
            System.out.println();
            System.out.println("Tienes seis opciones ");
            System.out.println("Contar - Modificar - Eliminar - Insertar - Mostrar - Terminar");
            System.out.print("Introduce la opcion: ");
            respuesta = console.nextLine();

            if (respuesta.equals(opciones[0])) {
                System.out.println();
                System.out.println("El array es de " + array.length + " cadenas");
            } else if (respuesta.equals(opciones[1])) {
                System.out.println();
                System.out.println("Introduce la cadena que vas a modificar");
                String modificada = console.nextLine();
                
                System.out.println();
                System.out.println("Introduce la cadena por la que la modificaras: ");
                String[] nuevos = new String[] {console.nextLine()};

                for (int i = 0; i <= array.length - 1; i ++){
                    if (modificada.equals(array[i])) {
                        array[i] = nuevos[0];
                    }
                }
                System.out.println("Nuevo arrays " + Arrays.toString(array));
            } else if (respuesta.equals(opciones[2])) {
                int extension = array.length;
                System.out.println("Introduce la cadena que quieres eliminar: ");
                
                String eliminada = console.nextLine();
                for (int j = 0; j <= array.length - 1; j ++) {
                    if (array[j].equals(eliminada)) {
                        array[j] = "NN";
                        extension--;
                    }
                }
                String[] nuevo = new String[extension];
                int posiciones = 0;
                for (int j = 0; j <= array.length- 1; j ++){
                    
                    if (array[j].equals("NN")) {
           
                    } else{
                        nuevo[posiciones] = array[j];
                        posiciones ++;
                    }
                }
                System.out.println("Nuevo array: " + Arrays.toString(nuevo));
                array = nuevo;
                
            } else if (respuesta.equals(opciones[3])) {
                System.out.println("Introduce la palabra a insertar: ");
                String insertado = console.nextLine();
                String[] nuevo = new String[array.length + 1];

                for (int i = 0; i <= array.length - 1; i++ ){
                    nuevo[i] = array[i];

                }
                nuevo[array.length] = insertado;
                array = nuevo;
                System.out.println("El nuevo array es igual a: " + Arrays.toString(array));
            } else if (respuesta.equals(opciones[4])) {
                System.out.println("ARRAY : " + Arrays.toString(array));
            } else if (respuesta.equals(opciones[5])) {
                System.out.println();
                System.out.println("FIN DEL PROGRAMA");
                break;
            }

        } while(true);

    }
}
