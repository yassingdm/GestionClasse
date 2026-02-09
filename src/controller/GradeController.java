package controller;

import model.Classe;
import model.Student;
import view.GradeManagementView;

/**
 * Contrôleur pour la gestion des notes
 */
public class GradeController {
    private Classe classe;
    private GradeManagementView view;

    public GradeController(Classe classe, GradeManagementView view) {
        this.classe = classe;
        this.view = view;
        this.view.setAddListener(e -> ajouterNote());
        this.view.setShowNotesListener(e -> afficherNotesEtudiant());
        this.view.setRefreshListener(e -> refresh());
    }

    public void refresh() {
        view.setStudents(classe.getEtudiants());
        view.showMoyennes(classe.getEtudiants());
    }

    private void ajouterNote() {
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

        String matiere = view.getMatiereInput();
        String noteStr = view.getNoteInput();

        if (matiere.isEmpty() || noteStr.isEmpty()) {
            view.showError("Tous les champs sont obligatoires.");
            return;
        }

        try {
            double note = Double.parseDouble(noteStr);
            if (note < 0 || note > 20) {
                view.showError("La note doit etre entre 0 et 20.");
                return;
            }
            etudiant.ajouterNote(matiere, note);
            view.showSuccess("Note ajoutee avec succes!");
            view.clearForm();
            view.showNotes(etudiant);
            refresh();
        } catch (NumberFormatException e) {
            view.showError("La note doit etre un nombre valide.");
        }
    }

    private void afficherNotesEtudiant() {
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

        view.showNotes(etudiant);
    }
}
