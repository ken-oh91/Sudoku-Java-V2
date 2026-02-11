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
        return scanner.nextInt();
    }

    public void jouer() {
        view.afficherMessage("Bonjour, vous êtes arrivé dans mon jeu de Sudoku Anti Symetric");
        System.out.println("Entrez votre pseudo : ");
        String pseudo = scanner.nextLine();
        System.out.println("Bienvenue " + pseudo +" Nous allons pouvoir Jouer : \n 1");

        // Initialisation de la partie
        this.genererPartie();

        // On récupère le plateau depuis l'objet grille pour l'afficher
        view.afficherGrille(grille.getGrilleSudoku());
    }

    // Dans SudokuController.java
    public void genererPartie() {
        // CORRECTION : On appelle la méthode DEPUIS l'objet grille
        // On lance le premier domino à la case (0,0)
        boolean succes = grille.buildGrille(0, 0);

        if (succes) {
            view.afficherMessage("La grille a été générée avec succès !");
        } else {
            view.afficherMessage("Erreur : Impossible de générer une grille valide.");
        }
    }
/**2. Ce qui va se passer dans la mémoire (Stack)
 Dès que tu tapes buildGrille(0, 0), Java va créer une "pile" d'appels impressionnante :
 buildGrille(0, 0) appelle buildGrille(0, 1)...
 ... qui appelle buildGrille(0, 2)...
 ... jusqu'à buildGrille(8, 8).
 Si la case (8, 8) trouve un chiffre, elle appelle buildGrille(9, 0).
 buildGrille(9, 0) touche la condition if (ligne == 9) et renvoie true.
 C'est là que le signal "Succès" remonte toute la pile comme une décharge électrique jusqu'à ton premier appel.
 */
}