package ud02;

import java.util.Scanner;

import java.util.Scanner;
public class Ejercicio20 {


    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        System.out.print("introduce el mes del año 1- 12 ");
        int mes = console.nextInt();
        System.out.println("Introduce el año;");
        int año = console.nextInt();
        int dias;

        switch (mes) {
            case 1:
                dias = 31;  
                break;
            case 2:
                if (año%4 == 0 && año%100 != 0 || año %400 == 0) {
                    dias = 29;
                } else {
                    dias = 28;

                }  
                break;
            case 3:
                dias = 31;  
                break;
            case 4:
                dias = 30;    
                break;
            case 5:
                dias = 31;  
                break;
            case 6:
                dias = 30;    
                break;
            case 7:
                dias = 31;  
                break;
            case 8:
                dias = 31;  
                break;
            case 9:
                dias = 30;    
                break;
            case 10:
                dias = 31;  
                break;
            case 11:
                dias = 30;    
                break;
            case 12:
                dias = 31;  
                break;
            default:
                System.out.println("Numero no valido");
                break;

       
        }
            System.out.println("Su mes tiene" + dias + "dias");
    }
}
// 
