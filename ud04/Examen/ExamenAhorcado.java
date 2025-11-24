package Examen;

import java.io.StringReader;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class ExamenAhorcado {
        
    static private final String[] palabras_secretas = {"reingenieria", "cubeta","tunelizacion", "protocolo",
    "puertos", "conexion", "broadcasting", "direccion","internet", "router", "switch", "wifi", "estandar", 
    "socket", "transporte","enlace", "capas", "arquitectura", "cliente", "servidor", "proxy", "firewall","redes", 
    "LAN", "WAN", "MAN", "hub", "concentrador", "datagrama", "puente","fibra", "TCP", "UDP", "mascara", "gateway", 
    "servidor", "DNS", "cliente","conmutacion", "circuito", "satelite", "coaxial", "microondas", "seÃ±al","ingrarrojos", 
    "token", "anillo", "bus", "control", "flujo", "congestion","enrutamiento", "aplicacion", "correo", "peertopeer"};

    public static String damePalabraAleatoria(){
        List<String> palabras = Arrays.asList(palabras_secretas);
        Collections.shuffle(palabras);
        return palabras.get(0);
    }

    public static void main(String[] args) {
        Scanner console = new Scanner(System.in);
        int ronda = 0; 
        int acumuladorVictorias = 0;
        final int VIDAS = 6;
        char respuesta = 's';
        while (respuesta == 's') {
        
        String pSecreta=ExamenAhorcado.damePalabraAleatoria();
        StringBuilder pSecretaAux = new StringBuilder(pSecreta);
        System.out.println(pSecreta);
        int longitudSecreta = (pSecretaAux.length() );
        StringBuilder pProgreso = new StringBuilder("X".repeat(longitudSecreta));
        
        
        int intento = 1;
        int victorias = 0;
        ronda ++;
        String palabra;
       
            while (victorias!= 1) {
                
                System.out.println("Ronda " + ronda);
                System.out.println("--------");
                System.out.println();
                    
                while (victorias != 1) {
                     
                    System.out.println("Ingresa una letra o una palabra a adivinar ");
                    palabra = console.nextLine();
                        int comprobante = pSecretaAux.indexOf(palabra);
                        char aux = palabra.charAt(0);
                        if (!palabra.equals(pSecreta) && palabra.length() > 1) {
                            System.out.print("No es esa la palabra secreta. ");
                            
                        } else 
                        while (comprobante != -1) {
                            if (palabra.length() == 1) {
                                pProgreso.setCharAt(comprobante, aux);
                            
                                pSecretaAux.setCharAt(comprobante, '@');
                            
                                comprobante = pSecretaAux.indexOf(palabra); 

                                if (pProgreso.equals(pSecreta)) {
                                    victorias ++;
                                    acumuladorVictorias ++;
                                    break;
                                }
                            } else {
                                if (palabra.equals(pSecreta)) {
                                    victorias ++;
                                    pSecretaAux = pSecretaAux.replace(0, longitudSecreta, "");
                                    comprobante = pSecretaAux.indexOf(palabra);

                                    acumuladorVictorias ++;
                            } else {
                                if (intento != VIDAS) {
                                    System.out.println("No es esa la palabra secreta. Llevas " + intento + " intentos: " + pProgreso);
                                    System.out.println();    
                                } else {
                                    System.out.println("Se agotaron los intentos. La palabra secreta era: " + pSecreta);
                                }       
                            }
                        }
                                   
                    }
                    if (intento >= VIDAS) {
                        System.out.println("Intento " + intento + ": " + pProgreso );
                        System.out.println("Se agotaron los intentos. La palabra secreta era: " + pSecreta);
                        victorias++;
                        break;
                            
                    } else if (victorias != 1) {
                        System.out.println("Intento " + intento + ": " + pProgreso );
                        System.out.println();
                        intento ++;
                    } else {
                        System.out.println("Adivinaste la palabra en " + intento + " intentos");
                        break;
                    }  
                }
            } 
            System.out.print(" ¿Quieres volver a jugar ? (s/n): ");
            respuesta = console.next().charAt(0);
            console.nextLine();  
        }
        System.out.println("--------");
        System.out.println("Estadisticas del juego:");
        System.out.println("Rondas jugadas: " + ronda );
        double porcentaje = acumuladorVictorias * 100 / ronda;
        String salida = String.format("Has acertado: %.2f %%  de %d rondas", porcentaje, ronda);
        System.out.println(salida );
        console.close();
    }
}
