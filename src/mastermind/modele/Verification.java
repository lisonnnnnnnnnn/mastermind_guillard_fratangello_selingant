/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.ArrayList;
import mastermind.console.MainConsole;

public class Verification {

    public static void main(String[] args) {

   Partie partie = new Partie(new Combinaison("RBRV"));

for (int i = 0; i < 10; i++) {
    partie.proposer("JJOO");
}

System.out.println(partie.getEtat());
System.out.println(partie.getNombreEssais());
System.out.println(partie.getSecretRevele());

Essai premier = partie.getEssai(0);
Essai dernier = partie.getEssai(9);

System.out.println(premier.getProposition().getCode());
System.out.println(premier.getResultat().getBienPlaces());
System.out.println(premier.getResultat().getMalPlaces());

System.out.println(dernier.getProposition().getCode());
System.out.println(dernier.getResultat().getBienPlaces());
System.out.println(dernier.getResultat().getMalPlaces());
    
    }
}