import java.util.Scanner;
import realestate.GUILogInForm;

/**
 * Starts the real estate management command-line application.
 */
public class Main {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            MainMenu mainMenu = new MainMenu(new Scanner(System.in));
            GUILogInForm login = new GUILogInForm(mainMenu);
            login.setVisible(true);
        });
//        Scanner scanner = new Scanner(System.in);
//        MainMenu mainMenu = new MainMenu(scanner);
//        mainMenu.showMenu();
//        scanner.close();
    }
}
