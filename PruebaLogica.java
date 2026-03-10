/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pruebalogica;

import java.lang.reflect.Array;
import java.util.*;

/**
 *
 * @author Yordin
 */
public class PruebaLogica {

    public static void main(String[] args) {

        Verificador ver = new Verificador();
        boolean key = true;
        int op;

        do {
            System.out.println("_------------menu-----------");
            System.out.println("salir : 0 ");
            System.out.println("adivinar el numero : 1");
            System.out.println("numero primo perfecto par o ninguno : 2");
            System.out.println(" juego ahorcados  : 3");
            System.out.println("------------------------------");
            System.out.println("diguite una opcion");
            op = ver.Numero("diguite una opcion");

            switch (op) {
                case 0 -> {
                    key = false;
                }

                case 1 -> {
                    adivinarNumero();
                    break;

                }
                case 2 -> {
                    numeroPrimooNo();
                    break;

                }
                case 3 -> {
                    ahoarcado();
                    break;

                }

                default -> {
                    System.out.println("opcion no valida ");
                }

            }
        } while (key);

    }

    public static void adivinarNumero() {
        Verificador ver = new Verificador();
        Random rand = new Random();
        int secreto = rand.nextInt(1000) + 1;
        boolean key = true;
        int intentos = 1;

        System.out.println("====================== ");
        System.out.println("Adinina un numero del 1 al 1000");
        System.out.println("====================== ");

        while (key) {
            int intento;
            System.out.println("diguita el numero secreto");
            intento = ver.Numero("diguita el numero secreto ");

            if (intento > secreto) {
                System.out.println("el numero secreto es menor que  " + intento);
            } else if (intento < secreto) {
                System.out.println("el numero secreto es mayor que  " + intento);
            }

            if (intento == secreto) {
                System.out.println("felicidades el numero " + intento + " es el numero secreto ");
                System.out.println("fin del juego  ");
                System.out.println("numero de intentos " + intentos);
                key = false;
            }
            intentos++;
        }
    }

    /*El programa pide al usuario un número entero positivo n.

Para cada número entre 1 y n:

Determinar si es primo.

Determinar si es perfecto. (Un número perfecto es igual a la suma de sus divisores propios. Por ejemplo, 6 = 1 + 2 + 3)*/
    public static void numeroPrimooNo() {
        System.out.println("====================== ");
        System.out.println("verificar si es primo , perfecto o ninguno");
        System.out.println("====================== ");
        Verificador ver = new Verificador();
        int valor;
        int perfect = 0;
        int aux;
        boolean perfecto = false;
        System.out.println("diguite el valor limite");
        valor = ver.Numero("diguite el valor limite ");

        for (int i = 1; i <= valor; i++) {
            for (int j = 1; j < i; j++) {
                if (i % j == 0) {
                    if (perfect == 0) {
                        perfect = j;
                        continue;
                    }
                    aux = j;
                    perfect = perfect + aux;

                }
                if (perfect == i) {
                    perfecto = true;
                }
            }
            if (!(perfecto) && i % i == 0 && perfect == 1) {
                System.out.println("numero :" + i + " primo ");
            } else if (perfecto) {
                System.out.println("numero " + i + " perfecto ");
            } else {
                System.out.println("numero : " + i + " ninguno ");
            }
            perfect = 0;
            perfecto = false;
        }

    }

    /* 3. Difícil: Juego del ahorcado (versión simple)

El programa elige una palabra secreta (por ejemplo de una lista).

El usuario intenta adivinar letra por letra.

Tiene un número limitado de fallos (por ejemplo 6).

Muestras el progreso parcial: _ _ a _ _*/
    public static void ahoarcado() {
        Factory fac = new Factory();
        int rpetidas = 0;
        String palabra;
        boolean win = false;
        boolean intentopalabra = false;
        boolean intentoletra = false;
        int intentos = 0;

        int vidas = 6;

        System.out.println("---------------------------------------");
        System.out.println("-----------AHORCADOOO-----------------------");
        System.out.println("---------------------------------------");
        System.out.println("-----------SOLO(6)VIDAS --------------------");

        String[] palabras = {
    "casa", "perro", "gato", "computadora",
    "escuela", "libro", "amigo", "ciudad", "oso", "samuel",
    "arbol", "mesa", "silla", "ventana", "puerta",
    "calle", "coche", "bicicleta", "avion", "tren",
    "mar", "rio", "montana", "bosque", "playa",
    "sol", "luna", "estrella", "nube", "lluvia",
    "fuego", "agua", "tierra", "viento", "piedra",
    "arena", "hielo", "nieve", "volcan",
    "flor", "hoja", "raiz", "semilla", "jardin",
    "parque", "plaza", "puente", "camino",
    "telefono", "teclado", "pantalla", "raton",
    "internet", "servidor", "programa", "codigo", "archivo",
    "musica", "cancion", "sonido", "silencio", "voz",
    "pelicula", "teatro", "actor", "escena", "imagen",
    "tiempo", "reloj", "minuto", "segundo", "hora",
    "dia", "noche", "semana", "ano",
    "numero", "letra", "palabra", "frase", "texto",
    "juego", "deporte", "equipo", "partido", "gol",
    "comida", "pan", "arroz", "pasta", "fruta",
    "casa", "perro", "gato", "computadora", "escuela", "libro", "amigo", "ciudad", "oso", "samuel",
    "arbol", "mesa", "silla", "ventana", "puerta", "calle", "coche", "bicicleta", "avion", "tren",
    "mar", "rio", "montana", "bosque", "playa", "sol", "luna", "estrella", "nube", "lluvia",
    "fuego", "agua", "tierra", "viento", "piedra", "arena", "hielo", "nieve", "volcan",
    "flor", "hoja", "raiz", "semilla", "jardin", "parque", "plaza", "puente", "camino",
    "telefono", "teclado", "pantalla", "raton", "internet", "servidor", "programa", "codigo", "archivo",
    "musica", "cancion", "sonido", "silencio", "voz", "guitarra", "piano", "violin", "bateria",
    "pelicula", "teatro", "actor", "actriz", "escena", "guion", "camara", "imagen", "foto",
    "tiempo", "reloj", "minuto", "segundo", "hora", "dia", "noche", "semana", "ano",
    "numero", "letra", "palabra", "frase", "texto", "idioma", "mensaje", "correo", "carta",
    "juego", "deporte", "balon", "equipo", "partido", "gol", "carrera", "salto", "fuerza",
    "comida", "pan", "arroz", "pasta", "sopa", "fruta", "manzana", "platano", "naranja",
    "bebida", "agua", "jugo", "cafe", "te", "leche", "azucar", "sal", "miel",
    "ropa", "camisa", "pantalon", "zapato", "calcetin", "chaqueta", "gorra", "abrigo", "bufanda",
    "persona", "nino", "nina", "adulto", "abuelo", "familia", "grupo", "gente", "vecino",
    "trabajo", "oficina", "empresa", "jefe", "empleado", "salario", "horario", "reunion", "proyecto",
    "idea", "memoria", "sueno", "mente", "emocion", "alegria", "tristeza", "calma"

};

        Random random = new Random();

        String palabrasecreta = palabras[random.nextInt(palabras.length)];
        /*System.out.println(palabrasecreta);*/

        char[] comparacion = palabrasecreta.toCharArray();

        char[] letaraUsadas = new char[31];

        char pparcial[] = new char[palabrasecreta.length()];

        for (int i = 0; i < pparcial.length; i++) {
            pparcial[i] = '*';
        }

        System.out.println(""
                + "-----------------------------------------");
        System.out.println("----------------REGLAS-------------");
        System.out.println("si usas una palabra equivocada son -2 vidas y un letra es - 1 ");
        System.out.println("puedes probar una palabra o solo una letra ");
        System.out.println("si usas una palabra equivocada son -2 vidas y un letra es - 1 ");
        System.out.println("si usas la misma letra ya usada antes sera -1 de vida ");
        System.out.println("------------------------------------------------------------");
        while (vidas > 0 && !(win)) {
            intentopalabra = false;
            intentoletra = false;

            intentos++;
            System.out.println("numero de vidas  : " + vidas);
            System.out.println(" tu progreso es ");
            System.out.print("{");
            System.out.print(pparcial);
            System.out.println("}");
            int lon = pparcial.length;
            System.out.println("la palabra tiene "+ lon + " letras ");

            palabra = fac.Elegir();
            System.out.println("Palabra elegida: " + palabra);

            if (palabra.length() > 1) {

                char palabra1[] = palabra.toCharArray();

                if (!(palabra1.length == comparacion.length)) {
                    System.out.println(" las palabras no coinciden ");
                    System.out.println(" buen intento  ");
                    if (palabra1.length < comparacion.length) {
                        System.out.println(" la palabra es " + palabra + " mas larga que la secreta  ");
                    } else {
                        System.out.println(" la palabra es " + palabra + " mas corta que la secreta  ");
                    }
                    intentopalabra = true;
                    vidas = vidascontador(intentoletra, intentopalabra, vidas);
                    continue;

                }
                int longitud = comparacion.length;
                int contador = 0;
                for (int i = 0; i < comparacion.length; i++) {
                    if (Character.toUpperCase(palabra1[i]) == Character.toUpperCase(comparacion[i])) {

                        pparcial[i] = comparacion[i];
                        contador++;
                    }
                }

                if (contador == longitud) {
                    win = true;
                    break;
                }

                intentopalabra = true;
                vidas = vidascontador(intentoletra, intentopalabra, vidas);

            } else {
                if (palabra.length() < 2) {

                    char letra = palabra.charAt(0);

                    boolean match = false;
                    int longitud = comparacion.length;

                    for (int i = 0; i < pparcial.length; i++) {
                        if (letra == pparcial[i]) {
                            System.out.println(" letra ya utilizada" + letra + "");
                            intentoletra = true;
                            vidas = vidascontador(intentoletra, intentopalabra, vidas);
                            break;
                        }
                    }

                    int contador = 0;
                    for (int i = 0; i < comparacion.length; i++) {
                        if (Character.toUpperCase(letra) == Character.toUpperCase(comparacion[i]) && pparcial[i] == '*') {

                            pparcial[i] = comparacion[i];
                            match = true;
                        }
                    }

                    for (int i = 0; i < comparacion.length; i++) {
                        if (Character.toUpperCase(pparcial[i]) == Character.toUpperCase(comparacion[i])) {
                            contador++;
                        }
                    }

                    if (!match) {
                        intentoletra = true;
                        vidas = vidascontador(intentoletra, intentopalabra, vidas);
                    }
                    if (contador == comparacion.length) {
                        win = true;
                        break;
                    }
                }

            }

        }

        if (win) {
            System.out.println("-----------------------------");
            System.out.println("   # ganaste #");
            System.out.println("---la palabra es -- " + palabrasecreta);
            System.out.println(" cos los intentos " + intentos + " y con las vidas restantes " + vidas);
            System.out.println("-----------------------------");
        }

        if (!win) {
            System.out.println("-----------------------------");
            System.out.println("   # perdiste #");
            System.out.println("---la palabra era -- " + palabrasecreta);
            System.out.println(" con los intentos " + intentos);
            System.out.println("-----------------------------");
        }

    }

    public static int vidascontador(boolean letra, boolean palabra, int v) {
        if (palabra) {
            v = v - 2;
        }
        if (letra) {
            v = v - 1;
        }

        return v;
    }
    
    
    public static void ahorros (){
        Verificador ver = new Verificador();
        int allmoney = 3000000 ;
        
        System.out.println("all the money that i have at this moment is " +allmoney + " dont screw it up you bullshit ");
        System.out.println(" but i have more things to buy , but no be so quick first of all think , i wont get more ");
        
        
                
        
    }

}
