public class Deportivas {
    public static void main(String[] args) {
        
        final double PRECIO_ZAPATILLAS = 85.00;      
        double RebajaZapatillas = PRECIO_ZAPATILLAS - (PRECIO_ZAPATILLAS * 15 / 100);
        System.out.println("El precio de las zapatillas es de " + PRECIO_ZAPATILLAS + " pero con el descuento se te queda en " + RebajaZapatillas  );
    }
}