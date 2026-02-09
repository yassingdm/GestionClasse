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
        this.view.setAddListener(e -> ajouterEtudiant());
        this.view.setUpdateListener(e -> modifierEtudiant());
        this.view.setDeleteListener(e -> supprimerEtudiant());
        this.view.setRefreshListener(e -> refresh());
    }

    public void refresh() {
        view.setStudents(classe.getEtudiants());
    }

    private void ajouterEtudiant() {
        String nom = view.getNomInput();
        String prenom = view.getPrenomInput();
        String ageStr = view.getAgeInput();

        if (nom.isEmpty() || prenom.isEmpty() || ageStr.isEmpty()) {
            view.showError("Tous les champs sont obligatoires.");
            return;
        }

        try {
            int age = Integer.parseInt(ageStr);
            if (age < 1 || age > 100) {
                view.showError("L'age doit etre entre 1 et 100.");
                return;
            }
            classe.ajouterEtudiant(nom, prenom, age);
            view.showSuccess("Etudiant ajoute avec succes!");
            view.clearForm();
            refresh();
        } catch (NumberFormatException e) {
            view.showError("L'age doit etre un nombre valide.");
        }
    }

    private void modifierEtudiant() {
        int id = view.getSelectedStudentId();
        if (id < 0) {
            view.showError("Selectionnez un etudiant.");
            return;
        }

        Student etudiant = classe.getEtudiant(id);
        if (etudiant == null) {
            view.showError("Etudiant non trouve.");
            return;
        }

        String nom = view.getNomInput();
        String prenom = view.getPrenomInput();
        String ageStr = view.getAgeInput();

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
                    view.showError("L'age doit etre entre 1 et 100.");
                    return;
                }
                etudiant.setAge(age);
                modifie = true;
            } catch (NumberFormatException e) {
                view.showError("L'age doit etre un nombre valide.");
                return;
            }
        }

        if (modifie) {
            view.showSuccess("Etudiant modifie avec succes!");
            view.clearForm();
            refresh();
        } else {
            view.showMessage("Aucune modification effectuee.");
        }
    }

    private void supprimerEtudiant() {
        int id = view.getSelectedStudentId();
        if (id < 0) {
            view.showError("Selectionnez un etudiant.");
            return;
        }

        if (!view.confirmAction("Supprimer cet etudiant ?")) {
            return;
        }

        if (classe.supprimerEtudiant(id)) {
            view.showSuccess("Etudiant supprime avec succes!");
            refresh();
        } else {
            view.showError("Etudiant non trouve.");
        }
    }
}
