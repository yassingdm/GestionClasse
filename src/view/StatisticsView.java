package view;

import model.Classe;
import model.Student;
import java.util.List;

/**
 * Vue pour afficher les statistiques
 */
public class StatisticsView {

    public void afficherStatistiques(Classe classe) {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║       STATISTIQUES DE LA CLASSE           ║");
        System.out.println("╚════════════════════════════════════════════╝");
        
        System.out.println("\nInformations générales:");
        System.out.println(classe);
        
        List<Student> etudiants = classe.getEtudiants();
        if (etudiants.isEmpty()) {
            System.out.println("\n⚠ Aucun étudiant dans la classe.");
            return;
        }

        // Meilleur étudiant
        Student meilleur = null;
        double meilleureMoyenne = -1;
        for (Student e : etudiants) {
            if (e.getMoyenne() > meilleureMoyenne) {
                meilleureMoyenne = e.getMoyenne();
                meilleur = e;
            }
        }

        if (meilleur != null && meilleureMoyenne > 0) {
            System.out.printf("\n🏆 Meilleur étudiant: %s %s (Moyenne: %.2f/20)\n",
                    meilleur.getPrenom(), meilleur.getNom(), meilleureMoyenne);
        }

        // Taux de présence moyen
        double tauxPresenceMoyen = 0;
        for (Student e : etudiants) {
            tauxPresenceMoyen += e.getTauxPresence();
        }
        tauxPresenceMoyen /= etudiants.size();
        System.out.printf("📊 Taux de présence moyen: %.1f%%\n", tauxPresenceMoyen);
    }

    public void afficherMessage(String message) {
        System.out.println("\n" + message);
    }
}
