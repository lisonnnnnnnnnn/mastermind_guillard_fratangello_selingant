/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

import java.util.ArrayList;

public class Partie {

    private final Combinaison secret;
    private final ArrayList<Essai> essais;
    private String etat;

    public static final int MAX_ESSAIS = 10;

    public Partie(Combinaison secret) {
        this.secret = secret;
        this.essais = new ArrayList<>();
        this.etat = "en cours";
    }
public int getNombreEssais() {
    return essais.size();
}

public Essai getEssai(int i) {
    return essais.get(i);
}

public String getEtat() {
    return null;
}
public boolean estTerminee() {

    if (etat.equals("gagnee") || etat.equals("perdue")) {
        return true;
    }

    return false;
}
public String getSecretRevele() {

    if (estTerminee()) {
        return secret.getCode();
    }

    return "? ? ? ?";
}
public boolean proposer(String saisie) {

    if (estTerminee() || !Combinaison.estValide(saisie)) {
        return false;
    }

    String texte = Combinaison.normaliser(saisie);

    Combinaison proposition = new Combinaison(texte);

    Resultat resultat = Evaluateur.evaluer(secret, proposition);

    Essai essai = new Essai(proposition, resultat);

    essais.add(essai);

    if (resultat.getBienPlaces() == 4) {
        etat = "gagnee";

    } else if (getNombreEssais() == MAX_ESSAIS) {
        etat = "perdue";
    }

    return true;
}
}