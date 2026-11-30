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
     public static void main(String[] args) {
         
        Combinaison secret = new Combinaison("RBRV");
        Combinaison proposition = new Combinaison("BRRR");

        Evaluateur.evaluer(secret, proposition);
    }
}
