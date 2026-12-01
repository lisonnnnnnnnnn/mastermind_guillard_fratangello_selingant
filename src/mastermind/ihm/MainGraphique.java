package mastermind.ihm;

import mastermind.modele.*;
import javax.swing.*;
import java.awt.GridLayout;

public class MainGraphique {

    public static void main(String[] args) {

        Partie partie = new Partie(new Combinaison("RBRV"));

        partie.proposer("JJOO");

        LigneGraphique ligne1 = new LigneGraphique(1);
        LigneGraphique ligne2 = new LigneGraphique(2);

        ligne1.afficher(partie.getEssai(0));
        ligne2.afficher(null);

        JPanel panneau = new JPanel(new GridLayout(2, 1));

        panneau.add(ligne1);
        panneau.add(ligne2);

        JOptionPane.showMessageDialog(null, panneau);
    }
}
