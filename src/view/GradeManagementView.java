package view;

import model.Student;
import java.util.Map;
import java.util.Scanner;

/**
 * Vue pour la gestion des notes
 */
public class GradeManagementView {
    private Scanner scanner;

    public GradeManagementView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void afficherMenuGestionNotes() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║         GESTION DES NOTES                 ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("1. Ajouter une note");
        System.out.println("2. Afficher les notes d'un étudiant");
        System.out.println("3. Afficher les moyennes de tous les étudiants");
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

    public String[] lireInfosNote() {
        System.out.print("Matière: ");
        String matiere = scanner.nextLine().trim();
        System.out.print("Note (0-20): ");
        String note = scanner.nextLine().trim();
        return new String[]{matiere, note};
    }

    public void afficherNotesEtudiant(Student etudiant) {
        System.out.println("\n--- Notes de " + etudiant.getPrenom() + " " + etudiant.getNom() + " ---");
        Map<String, Double> notes = etudiant.getNotes();
        if (notes.isEmpty()) {
            System.out.println("⚠ Aucune note enregistrée.");
        } else {
            for (Map.Entry<String, Double> entry : notes.entrySet()) {
                System.out.printf("%s: %.2f/20\n", entry.getKey(), entry.getValue());
            }
            System.out.printf("\nMoyenne générale: %.2f/20\n", etudiant.getMoyenne());
        }
    }

    public void afficherMoyennes(java.util.List<Student> etudiants) {
        if (etudiants.isEmpty()) {
            System.out.println("\n⚠ Aucun étudiant dans la classe.");
            return;
        }
        System.out.println("\n--- Moyennes des étudiants ---");
        for (Student etudiant : etudiants) {
            System.out.printf("ID: %d | %s %s | Moyenne: %.2f/20\n",
                    etudiant.getId(), etudiant.getPrenom(), etudiant.getNom(), etudiant.getMoyenne());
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
