import java.util.Scanner;

public class ProductoEscalar {
    public static void main(String[] args) {
        
        Scanner console = new Scanner(System.in);
        
        int[] lista1 = new int[3];
        int longitud1 = lista1.length;
        
        int[] lista2 = new int[3];
        int longitud2 = lista2.length;
       
        System.out.println("introduce los tres primeros enteros: ");
        
        for (int i = longitud1 - 1; i >= 0; i -- ){
            lista1[i] = console.nextInt();
        }
        System.out.println("introduce los tres enteros restantes : ");
        
        for (int i = longitud2 - 1; i >= 0; i -- ){
            lista2[i] = console.nextInt();
        }
        
        int  productoEscalar = (lista1[0] * lista2[0]) + (lista1[1] * lista2[1]) + (lista1[2] * lista2[2]);
        System.out.println(productoEscalar);
    }
}
// CAmbiar en cada generico 