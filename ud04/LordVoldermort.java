import java.util.Scanner;

public class LordVoldermort {
    public static void main(String[] args) {
        

        Scanner console = new Scanner(System.in);

        boolean anagrama = false;

        
        int casos = console.nextInt();
        console.nextLine();
        for (int i = 1; i <= casos; i++) {
            
            String frase1 = console.nextLine();
            String frase2 = console.nextLine();
            String tramo2;
            String tramo1;
            frase1 = frase1.replaceAll(" ", "")
;
            frase2 = frase2.replaceAll(" ", "");
            
             
            int longitud = frase1.length();
            int longitud2 = frase2.length();

            if (longitud != longitud2) {
                    anagrama = false;
            } else{
                
                for (int j = longitud -1; j >= 0; j--) {
                char car1 = frase1.charAt(j );
        
                int comprobante = frase2.indexOf(car1);

                if (comprobante != -1) {
                    anagrama = true;
                    
                if (comprobante == 0) {
                    tramo1 = "";
                } else {
                    tramo1 = frase2.substring(0,comprobante);
                }

                if (comprobante == longitud2) {
                    tramo2 = "";
                }else{
                    tramo2 = frase2.substring(comprobante +1, longitud2 );
                }
                    
                    frase2 = tramo1 + tramo2;
                    longitud2 = frase2.length();
                }else {
                    anagrama = false;
                    break;
                }
                }
            }
            if (anagrama) {
                System.out.println("SI");
            } else {
                System.out.println("NO");
            }
        }
    }
}
