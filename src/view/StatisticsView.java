package view;

import java.awt.BorderLayout;
import java.awt.Font;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import model.Classe;
import model.Student;

/**
 * Vue pour afficher les statistiques
 */
public class StatisticsView extends JPanel {
    private final JLabel classeLabel;
    private final JLabel effectifLabel;
    private final JLabel moyenneLabel;
    private final JLabel meilleurLabel;
    private final JLabel presenceLabel;
    private final JTextArea detailsArea;

    public StatisticsView() {
        setLayout(new BorderLayout(16, 16));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JLabel title = new JLabel("Statistiques de la classe");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 18f));
        add(title, BorderLayout.NORTH);

        JPanel summaryPanel = new JPanel(new java.awt.GridLayout(0, 1, 6, 6));
        classeLabel = new JLabel();
        effectifLabel = new JLabel();
        moyenneLabel = new JLabel();
        meilleurLabel = new JLabel();
        presenceLabel = new JLabel();

        summaryPanel.add(classeLabel);
        summaryPanel.add(effectifLabel);
        summaryPanel.add(moyenneLabel);
        summaryPanel.add(meilleurLabel);
        summaryPanel.add(presenceLabel);

        detailsArea = new JTextArea(8, 40);
        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);

        add(summaryPanel, BorderLayout.CENTER);
        add(detailsArea, BorderLayout.SOUTH);
    }

    public void updateStatistics(Classe classe) {
        List<Student> etudiants = classe.getEtudiants();
        classeLabel.setText("Classe: " + classe.getNomClasse());
        effectifLabel.setText("Nombre d'etudiants: " + etudiants.size());
        moyenneLabel.setText(String.format("Moyenne de la classe: %.2f", classe.getMoyenneClasse()));

        Student meilleur = null;
        double meilleureMoyenne = -1;
        for (Student e : etudiants) {
            if (e.getMoyenne() > meilleureMoyenne) {
                meilleureMoyenne = e.getMoyenne();
                meilleur = e;
            }
        }

        if (meilleur != null && meilleureMoyenne > 0) {
            meilleurLabel.setText(String.format(
                    "Meilleur etudiant: %s %s (%.2f/20)",
                    meilleur.getPrenom(),
                    meilleur.getNom(),
                    meilleureMoyenne
            ));
        } else {
            meilleurLabel.setText("Meilleur etudiant: -");
        }

        double tauxPresenceMoyen = 0;
        if (!etudiants.isEmpty()) {
            for (Student e : etudiants) {
                tauxPresenceMoyen += e.getTauxPresence();
            }
            tauxPresenceMoyen /= etudiants.size();
        }
        presenceLabel.setText(String.format("Taux de presence moyen: %.1f%%", tauxPresenceMoyen));

        detailsArea.setText(classe.toString());
    }
}
