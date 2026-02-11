public class ConsoleView {

    public void afficherMessage(String message) {
        System.out.println(message);
    }

    public void afficherGriller(int grille[][]) {
        for (int[] ligne : grille) {
            System.out.println("-----ligne----");
            for (int cellule : ligne) {
                System.out.println(ligne);
                System.out.print((cellule == 0) ? ". " : cellule + " ");
            }
            System.out.println("-----ligne----");
        }
    }
}
