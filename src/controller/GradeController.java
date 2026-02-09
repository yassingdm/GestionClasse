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
    }

    public void gererNotes() {
        boolean continuer = true;
        while (continuer) {
            view.afficherMenuGestionNotes();
            int choix = view.lireChoix();

            switch (choix) {
                case 1:
                    ajouterNote();
                    break;
                case 2:
                    afficherNotesEtudiant();
                    break;
                case 3:
                    afficherMoyennes();
                    break;
                case 4:
                    continuer = false;
                    break;
                default:
                    view.afficherErreur("Option invalide. Veuillez réessayer.");
            }
        }
    }

    private void ajouterNote() {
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

        String[] infos = view.lireInfosNote();
        String matiere = infos[0];
        String noteStr = infos[1];

        if (matiere.isEmpty() || noteStr.isEmpty()) {
            view.afficherErreur("Tous les champs sont obligatoires.");
            return;
        }

        try {
            double note = Double.parseDouble(noteStr);
            if (note < 0 || note > 20) {
                view.afficherErreur("La note doit être entre 0 et 20.");
                return;
            }
            etudiant.ajouterNote(matiere, note);
            view.afficherSucces("Note ajoutée avec succès!");
        } catch (NumberFormatException e) {
            view.afficherErreur("La note doit être un nombre valide.");
        }
    }

    private void afficherNotesEtudiant() {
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

        view.afficherNotesEtudiant(etudiant);
    }

    private void afficherMoyennes() {
        view.afficherMoyennes(classe.getEtudiants());
    }
}
