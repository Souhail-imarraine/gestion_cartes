
import com.bankcard.ui.MainMenu;

/**
 * Main class for the Bank Card Management System
 */
public class Main {
    public static void main(String[] args) {
        System.out.println("Démarrage du système de gestion des cartes bancaires...");
        
        try {
            MainMenu mainMenu = new MainMenu();
            mainMenu.start();
        } catch (Exception e) {
            System.err.println("Erreur fatale lors du démarrage de l'application:");
            System.err.println(e.getMessage());
            e.printStackTrace();
        }
    }
}