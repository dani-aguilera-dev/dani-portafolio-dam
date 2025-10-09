package ud02;
import java.util.Scanner;
public class Ejercicio7repetitivo {
    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);

        int limiteSupe;
        int limiteIn;
        int indicador = 0;
        int num = 1;
        int sumaRango = 0;
        int sumaFuera = 0;
        int sumaIgual = 0;
        do{
            
        System.out.println("Introduce el limite inferior");
        limiteSupe = console.nextInt();

        System.out.println("introduce el limite superior");
        limiteIn = console.nextInt();
            
        if (limiteSupe >= limiteIn) {
            indicador ++;
        } else {
            indicador --;
        }
        }while (indicador > 0);
       
        
        while (num != 0) {
        System.out.println("Introduce numero ( 0 para finalizar ) ");
        num = console.nextInt();   
            if (num > limiteSupe && num < limiteIn) {
                sumaRango += num;
            }else if (num == limiteSupe || num == limiteIn) {
                sumaIgual += 1;
            }else{
                sumaFuera += 1;
            }
        }
        System.out.println("La suma del intervalo es de : " + sumaRango);
        System.out.println("Fuera del rango habian (puede ser el igual al limite) " + sumaFuera);
        if (sumaFuera > 0) {
        System.out.println("Si se han introducido numeros iguales a los limites");    
        }else{
        System.out.println("No se han introducido ningun limite");        
        }
    }

    }   



