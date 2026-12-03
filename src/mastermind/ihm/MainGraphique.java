package mastermind.ihm;



public class MainGraphique {

    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(
            () -> new FenetreJeu().setVisible(true)
        );
    }
    
}