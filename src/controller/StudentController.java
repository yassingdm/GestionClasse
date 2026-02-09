package controller;

import model.Classe;
import model.Student;
import view.StudentManagementView;

/**
 * Contrôleur pour la gestion des étudiants
 */
public class StudentController {
    private Classe classe;
    private StudentManagementView view;

    public StudentController(Classe classe, StudentManagementView view) {
        this.classe = classe;
        this.view = view;
    }

    public void gererEtudiants() {
        boolean continuer = true;
        while (continuer) {
            view.afficherMenuGestionEtudiants();
            int choix = view.lireChoix();

            switch (choix) {
                case 1:
                    ajouterEtudiant();
                    break;
                case 2:
                    afficherEtudiants();
                    break;
                case 3:
                    modifierEtudiant();
                    break;
                case 4:
                    supprimerEtudiant();
                    break;
                case 5:
                    continuer = false;
                    break;
                default:
                    view.afficherErreur("Option invalide. Veuillez réessayer.");
            }
        }
    }

    private void ajouterEtudiant() {
        String[] infos = view.lireInfosEtudiant();
        String nom = infos[0];
        String prenom = infos[1];
        String ageStr = infos[2];

        if (nom.isEmpty() || prenom.isEmpty() || ageStr.isEmpty()) {
            view.afficherErreur("Tous les champs sont obligatoires.");
            return;
        }

        try {
            int age = Integer.parseInt(ageStr);
            if (age < 1 || age > 100) {
                view.afficherErreur("L'âge doit être entre 1 et 100.");
                return;
            }
            classe.ajouterEtudiant(nom, prenom, age);
            view.afficherSucces("Étudiant ajouté avec succès!");
        } catch (NumberFormatException e) {
            view.afficherErreur("L'âge doit être un nombre valide.");
        }
    }

    private void afficherEtudiants() {
        view.afficherEtudiants(classe.getEtudiants());
    }

    private void modifierEtudiant() {
        int id = view.lireIdEtudiant();
        if (id < 0) {
            view.afficherErreur("ID invalide.");
            return;
        }

        Student etudiant = classe.getEtudiant(id);
        if (etudiant == null) {
            view.afficherErreur("Étudiant non trouvé.");
            return;
        }

        String[] infos = view.lireInfosModification();
        String nom = infos[0];
        String prenom = infos[1];
        String ageStr = infos[2];

        boolean modifie = false;

        if (!nom.isEmpty()) {
            etudiant.setNom(nom);
            modifie = true;
        }

        if (!prenom.isEmpty()) {
            etudiant.setPrenom(prenom);
            modifie = true;
        }

        if (!ageStr.isEmpty()) {
            try {
                int age = Integer.parseInt(ageStr);
                if (age < 1 || age > 100) {
                    view.afficherErreur("L'âge doit être entre 1 et 100.");
                    return;
                }
                etudiant.setAge(age);
                modifie = true;
            } catch (NumberFormatException e) {
                view.afficherErreur("L'âge doit être un nombre valide.");
                return;
            }
        }

        if (modifie) {
            view.afficherSucces("Étudiant modifié avec succès!");
        } else {
            view.afficherMessage("Aucune modification effectuée.");
        }
    }

    private void supprimerEtudiant() {
        int id = view.lireIdEtudiant();
        if (id < 0) {
            view.afficherErreur("ID invalide.");
            return;
        }

        if (classe.supprimerEtudiant(id)) {
            view.afficherSucces("Étudiant supprimé avec succès!");
        } else {
            view.afficherErreur("Étudiant non trouvé.");
        }
    }
}
