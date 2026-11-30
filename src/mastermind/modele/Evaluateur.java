/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;
import java.util.Arrays;

/**
 *
 * @author johnd
 */
public class Evaluateur {
     public static Resultat evaluer(Combinaison secret,
                                   Combinaison proposition) {

        int bienPlaces = 0;
        int malPlaces = 0;

        int[] resteSecret = new int[6];
        int[] resteProposition = new int[6];

        for (int i = 0; i < 4; i++) {

            String couleurSecret = secret.couleurA(i);
            String couleurProposition = proposition.couleurA(i);

            if (couleurSecret.equals(couleurProposition)) {

                bienPlaces++;

            } else {

                int indiceSecret =
                    Combinaison.COULEURS.indexOf(couleurSecret);

                int indiceProposition =
                    Combinaison.COULEURS.indexOf(couleurProposition);

                resteSecret[indiceSecret]++;
                resteProposition[indiceProposition]++;
            }
        }

        System.out.println("BP = " + bienPlaces);
        System.out.println(Arrays.toString(resteSecret));
        System.out.println(Arrays.toString(resteProposition));

        return new Resultat(bienPlaces, malPlaces);
    }
    
}
