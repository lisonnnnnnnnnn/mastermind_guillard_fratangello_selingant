package mastermind.ihm;

public class MainGraphique {
    public static void main(String[] args) {

        System.out.println("MAIN GRAPHIQUE LANCE");

     boolean demo = true; 
        System.out.println("Mode demo : " + demo);

        javax.swing.SwingUtilities.invokeLater(
            () -> new FenetreJeu(demo).setVisible(true)
        );
    }
}