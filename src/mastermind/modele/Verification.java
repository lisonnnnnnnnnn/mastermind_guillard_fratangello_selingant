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
    System.out.println(Combinaison.estValide("r b r v"));
System.out.println(Combinaison.estValide("RRRR"));
System.out.println(Combinaison.estValide("RBR"));
System.out.println(Combinaison.estValide("RBRVX"));
System.out.println(Combinaison.estValide("R ?RV"));
System.out.println(Combinaison.estValide(""));
String texte = Combinaison.normaliser("r b r v");

Combinaison c = new Combinaison(texte);

for (int i = 0; i < 4; i++) {
    System.out.println(c.couleurA(i));
    Random hasard1 = new Random(12);
Random hasard2 = new Random(12);

Combinaison c1 = Combinaison.tirer(hasard1);
Combinaison c2 = Combinaison.tirer(hasard2);

System.out.println(c1.getCode().equals(c2.getCode()));

System.out.println(Combinaison.estValide((String) c1.getCode()));
    
}
}
     
}
