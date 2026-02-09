package view;

import model.Student;
import java.util.List;
import java.util.Scanner;

/**
 * Vue pour la gestion des étudiants
 */
public class StudentManagementView {
    private Scanner scanner;

    public StudentManagementView(Scanner scanner) {
        this.scanner = scanner;
    }

    public void afficherMenuGestionEtudiants() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║      GESTION DES ÉTUDIANTS                ║");
        System.out.println("╚════════════════════════════════════════════╝");
        System.out.println("1. Ajouter un étudiant");
        System.out.println("2. Afficher tous les étudiants");
        System.out.println("3. Modifier un étudiant");
        System.out.println("4. Supprimer un étudiant");
        System.out.println("5. Retour au menu principal");
        System.out.print("\nChoisissez une option: ");
    }

    public int lireChoix() {
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public String[] lireInfosEtudiant() {
        System.out.println("\n--- Ajouter un nouvel étudiant ---");
        System.out.print("Nom: ");
        String nom = scanner.nextLine().trim();
        System.out.print("Prénom: ");
        String prenom = scanner.nextLine().trim();
        System.out.print("Age: ");
        String age = scanner.nextLine().trim();
        return new String[]{nom, prenom, age};
    }

    public int lireIdEtudiant() {
        System.out.print("\nEntrez l'ID de l'étudiant: ");
        try {
            return Integer.parseInt(scanner.nextLine().trim());
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    public void afficherEtudiants(List<Student> etudiants) {
        if (etudiants.isEmpty()) {
            System.out.println("\n⚠ Aucun étudiant dans la classe.");
            return;
        }
        System.out.println("\n--- Liste des étudiants ---");
        for (Student etudiant : etudiants) {
            System.out.println(etudiant);
        }
    }

    public String[] lireInfosModification() {
        System.out.println("\n--- Modifier un étudiant (laissez vide pour ne pas changer) ---");
        System.out.print("Nouveau nom: ");
        String nom = scanner.nextLine().trim();
        System.out.print("Nouveau prénom: ");
        String prenom = scanner.nextLine().trim();
        System.out.print("Nouvel age: ");
        String age = scanner.nextLine().trim();
        return new String[]{nom, prenom, age};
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
