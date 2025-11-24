

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class AhorcadoAlumnos {
        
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
        while (true){
            String pSecreta = AhorcadoAlumnos.damePalabraAleatoria();
            pSecreta = pSecreta.toUpperCase();
            StringBuilder pSecretoAux = new StringBuilder(pSecreta);
            
            int longitud = pSecretoAux.length();
            StringBuilder pProgeso = new StringBuilder(pSecretoAux);
            int longitud1 = pProgeso.length();
            System.out.println(pSecretoAux);
            
            pProgeso.setLength(0);
            pProgeso.append("X".repeat(longitud1));
            System.out.println(pProgeso);
            int ronda = 1;
            System.out.println("!Bienvenido al juego del ahorcado");
            System.out.println("Tu objetivo es adivinar la palabra secreta, ya sea por letra por letra o en su totalidad.");
            System.out.println("Cada vez que aciertes, la letra o la palabra completa se revelarán.");
            System.out.println("Pero ten cuidado: si te equivocas, perderas una oportunidad. Tienes un maximo de 6 intentos.");
            System.out.println("!Mucha suerte, y que comience el desafio!");
            System.out.println("------------------------------------------");

            while (true) {
                System.out.println("Ronda " + ronda);
                System.out.println("-----");
                System.out.println(); 
            
                System.out.print("Ingrese una letra o la palabra a adivinar");
                StringBuilder palabra = new StringBuilder(console.nextLine());
                
                String palabra1 = palabra.toString();
                int longitudPalabra = palabra.length();
                
                while (true) {
                    
                    if (longitudPalabra == 1) {
                        int comprobador = pSecretoAux.indexOf(palabra1);    
                        if (comprobador != -1) {
                            pSecretoAux.insert(comprobador, "");
                            pProgeso.replace(comprobador, comprobador, palabra1);
                            System.out.println(pProgeso);
                            
                            comprobador = pSecretoAux.indexOf(palabra1); 
                            
                            
                        }
                    break;
                    }
                }
        }
    }
    }
}



