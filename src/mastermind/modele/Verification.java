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
Random hasard1 = new Random(12);
Random hasard2 = new Random(12);

Combinaison c1 = Combinaison.tirer(hasard1);
Combinaison c2 = Combinaison.tirer(hasard2);

System.out.println(c1.getCode().equals(c2.getCode()));

System.out.println(Combinaison.estValide((String) c1.getCode()));
         
}
}
