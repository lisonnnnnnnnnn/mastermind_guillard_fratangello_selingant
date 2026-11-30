/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.console;
import mastermind.modele.*;
import java.util.Scanner;
import java.util.Random;
/**
 *
 * @author lison
 */
public class MainConsole {

    public static void afficherLigne(int numero, Essai essai) {

        System.out.print(numero + "\t");

        if (essai == null) {

            System.out.println(". . . .\t-\t-");

        } else {

            for (int i = 0; i < 4; i++) {

                System.out.print(
                    essai.getProposition().couleurA(i) + " "
                );
            }

            System.out.print("\t");

            System.out.print(
                essai.getResultat().getBienPlaces() + "\t"
            );

            System.out.println(
                essai.getResultat().getMalPlaces()
            );
        }
    }public static void afficherPlateau(Partie partie) {

    System.out.println("Essai\tProposition\tBP\tMP");

    for (int i = 0; i < Partie.MAX_ESSAIS; i++) {

        if (i < partie.getNombreEssais()) {

            afficherLigne(i + 1, partie.getEssai(i));

        } else {

            afficherLigne(i + 1, null);
        }
    }
}
}