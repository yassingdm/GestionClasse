package view;

import model.Student;
import java.util.Scanner;

/**
 * Vue pour la gestion de la présence
 */
public class AttendanceView {
    private Scanner scanner;

    public AttendanceView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void afficherMenuGestionPresence() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║       GESTION DE LA PRÉSENCE              ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("1. Marquer présence");
        System.out.println("2. Marquer absence");
        System.out.println("3. Afficher le registre de présence");
        System.out.println("4. Retour au menu principal");
        System.out.print("\nChoisissez une option: ");
    }

    public int lireChoix() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public int lireIdEtudiant() {
        System.out.print("\nEntrez l'ID de l'étudiant: ");
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void afficherRegistrePresence(java.util.List<Student> etudiants) {
        if (etudiants.isEmpty()) {
            System.out.println("\n⚠ Aucun étudiant dans la classe.");
            return;
        }
        System.out.println("\n--- Registre de présence ---");
        for (Student etudiant : etudiants) {
            System.out.printf("ID: %d | %s %s | Présences: %d | Absences: %d | Taux: %.1f%%\n",
                    etudiant.getId(), etudiant.getPrenom(), etudiant.getNom(),
                    etudiant.getPresences(), etudiant.getAbsences(), etudiant.getTauxPresence());
        }
    }

    public void afficherMessage(String message) {
        System.out.println("\n" + message);
    }

    public void afficherSucces(String message) {
        System.out.println("\n✓ " + message);
    }

    public void afficherErreur(String erreur) {
        System.out.println("\n❌ ERREUR: " + erreur);
    }
}
