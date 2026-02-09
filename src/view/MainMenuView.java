package view;

import java.awt.BorderLayout;
import java.awt.Font;
import javax.swing.BorderFactory;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JTextArea;
import model.Classe;

/**
 * Vue d'accueil
 */
public class MainMenuView extends JPanel {
    private final JLabel titreLabel;
    private final JTextArea resumeArea;

    public MainMenuView() {
        setLayout(new BorderLayout(16, 16));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        titreLabel = new JLabel("Bienvenue dans Gestion de classe");
        titreLabel.setFont(titreLabel.getFont().deriveFont(Font.BOLD, 20f));

        resumeArea = new JTextArea();
        resumeArea.setEditable(false);
        resumeArea.setFont(resumeArea.getFont().deriveFont(14f));
        resumeArea.setLineWrap(true);
        resumeArea.setWrapStyleWord(true);

        add(titreLabel, BorderLayout.NORTH);
        add(resumeArea, BorderLayout.CENTER);
    }

    public void updateSummary(Classe classe) {
        String resume = String.format(
                "Classe: %s\nNombre d'etudiants: %d\nMoyenne de la classe: %.2f",
                classe.getNomClasse(),
                classe.getNombreEtudiants(),
                classe.getMoyenneClasse()
        );
        resumeArea.setText(resume);
    }
}
