//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static void main(String[] args) {
        // En faisant "new JeuController()", le constructeur s'active
        // et fait le "new Scanner(System.in)" automatiquement.
        SudokuController monSudoku = new SudokuController();
        monSudoku.jouer();
    }
}
