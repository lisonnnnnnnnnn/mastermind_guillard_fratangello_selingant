/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.ArrayList;
import mastermind.console.MainConsole;

public class Verification {

    public static void main(String[] args) {

        Combinaison secret = new Combinaison("RBRV");

        ArrayList<Essai> essais = new ArrayList<>();

        Combinaison p1 = new Combinaison("JJOO");
        Resultat r1 = Evaluateur.evaluer(secret, p1);
        Essai e1 = new Essai(p1, r1);
        essais.add(e1);

        Combinaison p2 = new Combinaison("RRRR");
        Resultat r2 = Evaluateur.evaluer(secret, p2);
        Essai e2 = new Essai(p2, r2);
        essais.add(e2);

        Combinaison p3 = new Combinaison("BRRR");
        Resultat r3 = Evaluateur.evaluer(secret, p3);
        Essai e3 = new Essai(p3, r3);
        essais.add(e3);

        System.out.println(essais.size());

        Essai deuxieme = essais.get(1);

        System.out.println(deuxieme.getProposition().getCode());
        System.out.println(deuxieme.getResultat().getBienPlaces());
        System.out.println(deuxieme.getResultat().getMalPlaces());
        System.out.println("Essai\tProposition\tBP\tMP");

for (int i = 0; i < 10; i++) {

    if (i < essais.size()) {

        MainConsole.afficherLigne(i + 1, essais.get(i));

    } else {

        MainConsole.afficherLigne(i + 1, null);
    }
}
    }
}