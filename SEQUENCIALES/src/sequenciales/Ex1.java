/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package sequenciales;

import java.util.Scanner;

/**
 *
 * @author mca2560
 */
public class Ex1 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        //declarem las variables
        String nom = new String ();
        Scanner entrada = new Scanner (System.in);
        //el programa
        System.out.print ("Introdueix el teu nom: ");
        nom=entrada.nextLine();
        //sortida de programa
        System.out.println ("Hola "+nom);
    }
    
}
