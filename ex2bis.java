import javax.swing.JOptionPane;

public class ex2bis {


    public static void main(String[] args) {
        //Initialisation des variables
        String answerA = "Paris";
        String answerB = "21";
        int goodAnswers = 0;
        String input;

        //Questions et ajout des points en fonction de la réponse
        input = JOptionPane.showInputDialog("Quelle est la capitale de la France ?");
        if (input.equals(answerA)) {
            goodAnswers += 10;
        }
        input = JOptionPane.showInputDialog("Combien fait 1 + 4 * 5 ?");
        if (input.equals(answerB)) {
            goodAnswers += 10;
        }

        //Appréciation en fonction du nombre de points
        if (goodAnswers == 0) {
            JOptionPane.showMessageDialog(null, "Tu peux revoir ce chapitre !");
        } else if (goodAnswers == 10) {
            JOptionPane.showMessageDialog(null, " Tu as compris l'essentiel !");
        } else {
            JOptionPane.showMessageDialog(null, " Bravo !");
        }

    }
}
