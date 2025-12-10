/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package org.yourcompany.yourproject;

import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author adolf
 */
public class Eljocdelpenjat {

    public static void main(String[] args) {
        String paraula = obtenirParaula();
        char[] estat = inicialitzarEstat(paraula);
        int errors = 0;

        System.out.println("PARAULA:");
        mostrarEstat(estat);

        while (errors < 6 && !paraulaCompletada(estat)) {
            System.out.println(" Errors: " + errors + "/6");
            mostrarNinot(errors);   

            char lletra = demanarLletra();

            if (actualitzarEstat(estat, paraula, lletra)) {
                System.out.println("Molt bé! La lletra '" + lletra + "' hi és!");
            } else {
                System.out.println("Ho sento! La lletra '" + lletra + "' no hi és!");
                errors++;
            }

            mostrarEstat(estat);
        }

        if (paraulaCompletada(estat)) {
            System.out.println(" Has guanyat! La paraula era: " + paraula);
        } else {
            mostrarNinot(errors);
            System.out.println(" Has perdut! La paraula era: " + paraula);
        }
    }

  

    static String[] PARAULES = {
        "hola","cadira","tisores","riu","fotografia","escala",
        "llibre","ordinador","ratoli","armari","pati","programa","columna"
    };

    static String[] DIBUIXOS = {
        """
           +---+
               |
               |
               |
              ===
        """,
        """
           +---+
           O   |
               |
               |
              ===
        """,
        """
           +---+
           O   |
           |   |
               |
              ===
        """,
        """
           +---+
           O   |
          /|   |
               |
              ===
        """,
        """
           +---+
           O   |
          /|\\  |
               |
              ===
        """,
        """
           +---+
           O   |
          /|\\  |
          /    |
              ===
        """,
        """
           +---+
           O   |
          /|\\  |
          / \\  |
              ===
        """
    };

    // Retorna una paraula aleatòria
    public static String obtenirParaula() {
        Random random = new Random();
        return PARAULES[random.nextInt(PARAULES.length)];
    }

    // Mostra el ninot segons els errors
    public static void mostrarNinot(int errors) {
        System.out.println(DIBUIXOS[errors]);
    }

    // Demana una lletra vàlida
    public static char demanarLletra() {
        Scanner teclat = new Scanner(System.in);
        char lletra;
        do {
            System.out.print("Entra una lletra: ");
            lletra = teclat.next().toLowerCase().charAt(0);
        } while (lletra < 'a' || lletra > 'z');
        return lletra;
    }

    // Inicialitza l'estat amb '_'
    public static char[] inicialitzarEstat(String paraula) {
        char[] estat = new char[paraula.length()];
        for (int i = 0; i < estat.length; i++) {
            estat[i] = '_';
        }
        return estat;
    }

    // Actualitza l'estat i indica si la lletra hi és
    public static boolean actualitzarEstat(char[] estat, String paraula, char lletra) {
        boolean encert = false;
        for (int i = 0; i < paraula.length(); i++) {
            if (paraula.charAt(i) == lletra) {
                estat[i] = lletra;
                encert = true;
            }
        }
        return encert;
    }

    // Mostra l'estat actual
    public static void mostrarEstat(char[] estat) {
        for (char c : estat) {
            System.out.print(c + " ");
        }
        System.out.println();
    }

    // Comprova si la paraula està completada
    public static boolean paraulaCompletada(char[] estat) {
        for (char c : estat) {
            if (c == '_') return false;
        }
        return true;
    }
}
