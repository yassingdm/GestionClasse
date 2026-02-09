package view;

import java.util.Scanner;

/**
 * Vue du menu principal avec les options de démarrage
 */
public class MainMenuView {
    private Scanner scanner;

    public MainMenuView() {
        this.scanner = new Scanner(System.in);
    }

    public void afficherMenuPrincipal() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║   GESTION DE CLASSE - MENU PRINCIPAL      ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("1. Gestion des étudiants");
        System.out.println("2. Gestion des notes");
        System.out.println("3. Gestion de la présence");
        System.out.println("4. Afficher les statistiques de la classe");
        System.out.println("5. Quitter");
        System.out.print("\nChoisissez une option: ");
    }

    public int lireChoix() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void afficherMessage(String message) {
        System.out.println("\n" + message);
    }

    public void afficherErreur(String erreur) {
        System.out.println("\n❌ ERREUR: " + erreur);
    }

    public void afficherSucces(String message) {
        System.out.println("\n✓ " + message);
    }

    public void pause() {
        System.out.println("\nAppuyez sur Entrée pour continuer...");
        scanner.nextLine();
    }

    public Scanner getScanner() {
        return scanner;
    }
}
