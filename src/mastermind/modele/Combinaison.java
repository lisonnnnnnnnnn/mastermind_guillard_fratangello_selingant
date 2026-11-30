/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;

/**
 *
 * @author lison
 */
public class Combinaison {
    private final String code;
    public static final String COULEURS = "RBVJOM";
    public Combinaison(String code) {
        this.code = code;
    }
    public String getcode() {
        return code;
    }
    public static String normaliser(String saisie) {
    if (saisie == null) {
        return "";
    }

    return saisie.replace(" ", "").toUpperCase();
}
    public static boolean estValide(String saisie) {
    String texte = normaliser(saisie);

    if (texte.length() != 4) {
        return false;
    }

    for (int i = 0; i < 4; i++) {
        if (COULEURS.indexOf(texte.charAt(i)) == -1) {
            return false;
        }
    }

    return true;
}
}
