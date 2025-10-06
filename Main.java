//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int nbNotes;
        float sommeNotes = 0;
        int boucleNotes = 0;
        System.out.println("Combien de notes souhaitez-vous saisir ?");
        nbNotes = scanner.nextInt();
        int[] listeNotes = new int[nbNotes];
        for (int i = 0; i < nbNotes; i++) {
            listeNotes[i] = scanner.nextInt();
            sommeNotes = sommeNotes + listeNotes[i];

        }
        do {
            if ( listeNotes[boucleNotes] > (sommeNotes * nbNotes)/(listeNotes.length + 1) ) {
                System.out.println(listeNotes[boucleNotes] + " est supérieur à la moyenne !");
            }
            boucleNotes = boucleNotes + 1;
        } while (boucleNotes < listeNotes.length);




    }
}