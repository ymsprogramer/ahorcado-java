/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package pruebalogica;

/**
 *
 * @author Yordin
 */
public class Factory {

    private Verificador ver = new Verificador();
    private int op;
    private String intento ;

    public String Elegir() {
        boolean key = true;

        while (key) {
            System.out.println(" haz tu intento? ");
            System.out.println(" Palabra : 1 ");
            System.out.println(" Letra : 2  ");
            op = ver.Numero("");

            switch (op) {
                case 1 -> {
                    System.out.println("-----------------");
                    System.out.println("Diguite la palabra  ");
                    intento = ver.Palabra("");
                    System.out.println("-----------------");
                    key = false;
                   

                    
                }
                case 2 -> {
                    System.out.println("-----------------");
                    System.out.println("Diguite la palabra  ");
                    intento = ver.Letra("");
                    System.out.println("-----------------");
                    key = false;


                    
                }
                default -> {
                    System.out.println("opcion no disponible");
                    continue ;
                }
            }
        }
         return intento;
        
    }

}
