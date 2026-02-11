import static java.lang.Math.random;

public class Grille {

    /**
     * 1. Grille (Le Modèle)
     * C'est le cerveau de ton Sudoku. C'est un fichier nommé Grille.java.
     * Ce qu'il contient : Ton tableau à deux dimensions int[][] cases.
     * Ce qu'il sait faire : Vérifier si un chiffre est déjà présent sur une ligne, une colonne ou un carré.
     * Pourquoi on l'initialise ? Pour que le Contrôleur ait une grille vide prête à être remplie.
     */
    private int[][] grilleSudoku = new int[9][9]; // Ceci est une grille de Sudoku


    public boolean placerChiffre(int ligne, int colonne, int valeur) {
        if (ligne < 0 || ligne > 8 || colonne < 0 || colonne > 8) {
            throw new IllegalArgumentException("Position hors de la grille (0-8) !");
        }
        if (valeur < 1 || valeur > 9) {
            throw new IllegalArgumentException("La valeur doit être comprise entre 1 et 9 !");
        }

        // Si on arrive ici, les arguments sont "légaux",
        // on peut vérifier les règles du Sudoku (doublons, etc.)
        // ...
        return true;
    }

    public boolean estChiffreEcartValide(int valeur) {
        if (valeur < 9 && valeur >= 0) {
            return true;
        }
        return false;
    }

    public boolean estPresentLigne(int grille[][]) {
         return true;
    }
    public boolean estPresentColonne(int grille[][]) {
        return true;
    }

    public static int genererNombreAleatoire(int min, int max) {
        return (int)(Math.random() * (max - min)) + min; // Je génére un chiffre compris dans mon écart Max Min
    }

    public boolean estValide(int ligne, int colonne, int valeur) {
        // Check toute les lignes
        /**
         * 012345678 (valeur colonne)
         * ------X--
         * ---------
         * ---------
         * ---------
         *
         * algo test toute la ligne ou est X
         */
        for (int i = 0; i < 9; i++) {
            if (this.grilleSudoku[ligne][i] == valeur) {
                return false;
            }
        }
        // Check toute les colonnes
        /**
         * *012345678 (valeur colonne)
         * 0---------
         * 1------X--
         * 2---------
         * 3---------
         * (valeur ligne)
         *
         * algo test toute la colonne ou est X
         */
        for (int j = 0; j < 9; j++) {
            if (this.grilleSudoku[j][colonne] == valeur) {
                return false;
            }
        }
        // Check Carré 3x3
        //je dois trouver le carré à tester.
        int debutCarreLigne = ligne - (ligne % 3); // Je récupère le début de ligne de mon carré
        int debutCarreColonne = colonne - (colonne % 3);
        for (int k = debutCarreLigne; k < debutCarreLigne + 3; k++) {
            for (int l = debutCarreColonne; k < debutCarreColonne + 3; k++) {
                if (this.grilleSudoku[k][l] ==  valeur) {
                    return false; // La valeur existe déjà dans le carré 3x3
                }
            }
        }
        return true;
        /**
         * Succes : La valeur n'existe pas sur :
         * Toute la ligne
         * Toute la colonne
         * Tout le carré de 3x3
         */
    }

    public void buildGrille(int ligne, int colonne) {
        //Condition Success Remplir une Grille ( C est aussi la condition de victoire du jeu )
        if (ligne == 9) {
            System.out.println("Succes Fonction");
        }
        // Calcul de la case Suivante
        // Si colonne vaut 8, c'est bout d'une ligne => passe à la next => +1 || sinon next Colonne est toujours la même pour l'instant
        int ligneSuivante = (colonne == 8) ? ligne + 1 : ligne;
        // Si colonne vaut 8, c est bout d'une ligne => on reset colonne : repart debut ligne || sinon rajoute + 1, continue parcours ligne.
        int colonneSuivante = (colonne == 8)? 0 : colonne + 1;
        // Le départ du remplissage : On part d'un chiffre aleatoire. On appellera la fonction en choisisant la premiere case.
        int depart = genererNombreAleatoire(1,9);
        // Boucle Essais Récursif
        for (int i = 0; i < 9; i++) {

        }
    }
}
