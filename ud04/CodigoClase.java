package ud04;

public class CodigoClase {
    public static void main(String[] args) {
        
        String numString = "123";
        System.out.println("Cadena original: " + numString);

        int numInt = Integer.parseInt(numString);
        System.out.println("int:  " + numInt);

        short numShort = Short.parseShort(numString);
        System.out.println("short: " + numShort);
    
        
        byte numByte = Byte.parseByte(numString);
        System.out.println("byte: " + numByte);


        double numDouble = Double.parseDouble(numString);
        System.out.println("double: " + numDouble);


        float numFloat = Float.parseFloat(numString);
        System.out.println("float: " + numFloat);
    
    
    }
}
