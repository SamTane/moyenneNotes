//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        //Initialisation des variables
        int nbNotes;
        float sommeNotes = 0;
        double moyenne;

        //On prend le nombre de notes que l'utilisateur souhaite saisir
        System.out.println("Combien de notes souhaitez-vous saisir ?");
        nbNotes = scanner.nextInt();

        //On créé une liste de taille équivalente au nombre de notes qu'il souhaite saisir
        int[] listeNotes = new int[nbNotes];

        //Pour chaque emplacement de la liste, on demande une note qu'on ajoute à la liste
        for (int i = 0; i < nbNotes; i++) {
            listeNotes[i] = scanner.nextInt();
            sommeNotes = sommeNotes + listeNotes[i];

        }
        //Calcul de la moyenne
        moyenne = sommeNotes / listeNotes.length;
        //Afficher les notes supérieures à la moyenne
        for (int note : listeNotes) {
            if (note > moyenne ) {
                System.out.println(note);
            }
        }
    }
}