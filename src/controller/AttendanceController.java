package controller;

import model.Classe;
import model.Student;
import view.AttendanceView;

/**
 * Contrôleur pour la gestion de la présence
 */
public class AttendanceController {
    private Classe classe;
    private AttendanceView view;

    public AttendanceController(Classe classe, AttendanceView view) {
        this.classe = classe;
        this.view = view;
    }

    public void gererPresence() {
        boolean continuer = true;
        while (continuer) {
            view.afficherMenuGestionPresence();
            int choix = view.lireChoix();

            switch (choix) {
                case 1:
                    marquerPresence();
                    break;
                case 2:
                    marquerAbsence();
                    break;
                case 3:
                    afficherRegistre();
                    break;
                case 4:
                    continuer = false;
                    break;
                default:
                    view.afficherErreur("Option invalide. Veuillez réessayer.");
            }
        }
    }

    private void marquerPresence() {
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

        etudiant.marquerPresence();
        view.afficherSucces("Présence marquée pour " + etudiant.getPrenom() + " " + etudiant.getNom());
    }

    private void marquerAbsence() {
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

        etudiant.marquerAbsence();
        view.afficherSucces("Absence marquée pour " + etudiant.getPrenom() + " " + etudiant.getNom());
    }

    private void afficherRegistre() {
        view.afficherRegistrePresence(classe.getEtudiants());
    }
}
