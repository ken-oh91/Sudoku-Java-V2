import java.util.Scanner;
public class SudokuController {
    private Scanner scanner;
    private Grille grille;
    private ConsoleView view;

    public SudokuController() {
        this.scanner = new Scanner(System.in);
        this.grille = new Grille();
        this.view = new ConsoleView();
    }


    public void saisirCase(String message) {
        view.afficherMessage("Entrez votre coup (ligne,colonne,valeur) ex: 1,2,5 :");
        String saisie = scanner.nextLine(); // on prend une ligne entiere de texte;
        String[] caseSaisie = saisie.split(",");
        // Verification du nombre d'élémént
        if(caseSaisie.length != 3 ){
            view.afficherMessage("❌ Format invalide ! Il faut 3 chiffres séparés par des virgules.");
            return;
        }
        try {
            // Transforamtion du texte en chiffre :
            int ligne = Integer.parseInt(caseSaisie[0].trim());
            int colonne = Integer.parseInt(caseSaisie[1].trim());
            int valeur = Integer.parseInt(caseSaisie[2].trim());

            if (grille.placerChiffre(ligne, colonne, valeur)) {
                view.afficherMessage("✅ Coup enregistré !");
            } else {
                view.afficherMessage("❌ Coup impossible (hors limites ou règle non respectée).");
            }
        } catch (NumberFormatException e) {
            view.afficherMessage("❌ Erreur : Vous devez entrer uniquement des nombres entiers !");
            System.err.println("ERREUR : Saisie non numérique !");
            e.printStackTrace();
        } catch (IllegalArgumentException e) {
        System.err.println("ERREUR FORMAT : " + e.getMessage());
        } finally {
            view.afficherMessage("--- Fin de la tentative de saisie ---");
        }
    }

    public int saisirNombre(String message) {
        System.out.println(message);
        while(!scanner.hasNextInt()) {
            scanner.next();
            System.out.println("Erreur, recommencez.");
        }
        return scanner.hasNextInt();
    }


    public void jouer() {
        view.afficherMessage("Bonjour, vous êtes arrivé dans mon jeu de Sudoku Anti Symetric");
        System.out.println("Entrez votre pseudo : ");
        String pseudo = scanner.nextLine();
        System.out.println("Bienvenue " + pseudo +" Nous allons pouvoir Jouer : \n 1");
        System.out.println("Entrez un numéro de Ligne : ");

    }

}
