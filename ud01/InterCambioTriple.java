package ud01;

public class InterCambioTriple {
            public static void main(String[] args) {
                
                char A = '1';
                char B = '2';
                char C = '3';
                
                
                

                char aux = A;
                A = C;
                C = B;
                B = aux;
                
                System.out.println("La letra C es igual a " + C);
                System.out.println("La letra B es igual a " + B);
                System.out.println("La letra A es igual a " + A);
            }
}
