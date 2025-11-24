package ud04;
public class CodigoClase3 {
     public static void main(String[] args) {
        

        StringBuilder sb = new StringBuilder(10);


        sb.append("Hello...");

        sb.append('!');
        
        
        sb.insert(8, " Java");


        sb.delete(5, 8);

        System.out.println(sb);
     }
}
