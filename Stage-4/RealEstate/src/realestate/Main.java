package realestate;

import java.util.Scanner;

/**
 * Starts the real estate management command-line application.
 */
public class Main {
    public static void main(String[] args) {
        java.awt.EventQueue.invokeLater(() -> {
            MainMenu mainMenu = new MainMenu(new Scanner(System.in));
            // The GUI windows exit the JVM when closed, so save whatever changed on the way out.
            Runtime.getRuntime().addShutdownHook(new Thread(mainMenu::save));
            GUILogInForm login = new GUILogInForm(mainMenu);
            login.setVisible(true);
        });
//        Scanner scanner = new Scanner(System.in);
//        MainMenu mainMenu = new MainMenu(scanner);
//        mainMenu.showMenu();
//        scanner.close();
    }
}
