/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mastermind.modele;
import java.util.Random;
/**
 *
 * @author lison
 */
public class Verification {

    public static void tester(String s, String p) {

        Combinaison secret = new Combinaison(s);
        Combinaison proposition = new Combinaison(p);

        Resultat resultat = Evaluateur.evaluer(secret, proposition);

        System.out.println(s + " / " + p
                + " : BP = " + resultat.getBienPlaces()
                + " / MP = " + resultat.getMalPlaces());
    }

    public static void main(String[] args) {

        tester("RBRV", "RBRV");
        tester("RBRV", "JJOO");
        tester("RBRV", "RRRR");
        tester("RBRV", "BRRR");
        tester("RBRV", "BRVR");
        tester("RBVJ", "BBOO");
        tester("RRBB", "BBRR");
        tester("RRRR", "RBBB");
        tester("RBVJ", "RBVM");
        tester("RBVJ", "OBOO");

tester("RBRV", "BRRR");
tester("RBRV", "JJOO");
tester("RBRV", "BRRR");
    }
}
