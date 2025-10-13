import java.util.Scanner;
import javax.swing.JOptionPane;


public class ex1bis {
    public static void main(String[] args) {
        int nombreEntier;
        String input = JOptionPane.showInputDialog("Saisissez un nombre :");
        //Saisir le nombre demandé

        nombreEntier = Integer.parseInt(input); //Convertir le String en Int
        if (nombreEntier < 100 && nombreEntier > 50) {
            //Afficher un message
            JOptionPane.showMessageDialog(null, nombreEntier +
                    " est bien compris entre 50 et 100 !");
        } else {
            JOptionPane.showMessageDialog(null, nombreEntier +
                    " n'est pas compris entre 50 et 100 !");
        }
    }
}
