/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebalogica;

/**
 *
 * @author Yordin
 */
import java.util.InputMismatchException;
import java.util.Scanner;

public class Verificador {

    private final static Scanner in = new Scanner(System.in);
    private int valor;
    private String palabra;

    public int Numero(String mensaje) {
        boolean op = true;
        while (op) {
            try {
                System.out.println("Diguite el numero entero ");
                valor = in.nextInt();
                in.nextLine();
                op = false;

            } catch (InputMismatchException e) {
                System.out.println("Por favor, ingresa un numero valido.");
                in.nextLine();
                continue;

            }
        }
        return valor;
    }

    public String Palabra(String mensaje) {

        boolean op = true;
        while (op) {
            try {
                System.out.println("Diguite una palabra ");
                palabra = in.nextLine().trim();
                if (palabra.matches("[a-zA-ZñÑáéíóúÁÉÍÓÚ]+")) { 
                    op = false;
                }

            } catch (InputMismatchException e) {
                System.out.println("Por favor, ingresa solo palabras validas");
                in.nextLine();
                continue;

            }
        }

        return palabra;

    }

    public String Letra(String mensaje) {

        boolean op = true;
        while (op) {
            try {
                System.out.println("Diguite una letra ");
                palabra = in.nextLine().trim();
                if (palabra.length() < 2) {
                    if (palabra.matches("[a-zA-ZñÑáéíóúÁÉÍÓÚ]+")) {
                        op = false;
                    }

                }

            } catch (InputMismatchException e) {
                System.out.println("Por favor, ingresa solo letras validas  validas");
                in.nextLine();
                continue;

            }
        }

        return palabra;

    }
}
