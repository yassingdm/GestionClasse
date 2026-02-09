package controller;

import model.Classe;
import model.Student;
import view.AttendanceView;

/**
 * Contrôleur pour la gestion de la présence
 */
public class AttendanceController {
    private final Classe classe;
    private final AttendanceView view;

    public AttendanceController(Classe classe, AttendanceView view) {
        this.classe = classe;
        this.view = view;
        this.view.setMarkPresentListener(e -> marquerPresence());
        this.view.setMarkAbsentListener(e -> marquerAbsence());
        this.view.setRefreshListener(e -> refresh());
    }

    public void refresh() {
        view.setStudents(classe.getEtudiants());
        view.setRegistre(classe.getEtudiants());
    }

    private void marquerPresence() {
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

        etudiant.marquerPresence();
        view.showSuccess("Presence marquee pour " + etudiant.getPrenom() + " " + etudiant.getNom());
        refresh();
    }

    private void marquerAbsence() {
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

        etudiant.marquerAbsence();
        view.showSuccess("Absence marquee pour " + etudiant.getPrenom() + " " + etudiant.getNom());
        refresh();
    }
}
