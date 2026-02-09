package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.List;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import model.Student;

/**
 * Vue pour la gestion des notes
 */
public class GradeManagementView extends JPanel {
    private final JComboBox<StudentItem> studentCombo;
    private final JTextField matiereField;
    private final JTextField noteField;
    private final JButton addButton;
    private final JButton showNotesButton;
    private final JButton refreshButton;
    private final JTextArea notesArea;
    private final DefaultTableModel moyennesModel;
    private final JTable moyennesTable;

    public GradeManagementView() {
        setLayout(new BorderLayout(16, 16));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JLabel title = new JLabel("Gestion des notes");
        add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(2, 4, 8, 8));
        formPanel.add(new JLabel("Etudiant"));
        formPanel.add(new JLabel("Matiere"));
        formPanel.add(new JLabel("Note"));
        formPanel.add(new JLabel("Actions"));

        studentCombo = new JComboBox<>();
        matiereField = new JTextField();
        noteField = new JTextField();

        JPanel actionsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        addButton = new JButton("Ajouter une note");
        showNotesButton = new JButton("Afficher les notes");
        refreshButton = new JButton("Rafraichir");
        actionsPanel.add(addButton);
        actionsPanel.add(showNotesButton);
        actionsPanel.add(refreshButton);

        formPanel.add(studentCombo);
        formPanel.add(matiereField);
        formPanel.add(noteField);
        formPanel.add(actionsPanel);

        add(formPanel, BorderLayout.CENTER);

        notesArea = new JTextArea(8, 40);
        notesArea.setEditable(false);
        notesArea.setLineWrap(true);
        notesArea.setWrapStyleWord(true);

        moyennesModel = new DefaultTableModel(
                new Object[]{"ID", "Prenom", "Nom", "Moyenne"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        moyennesTable = new JTable(moyennesModel);

        JPanel bottomPanel = new JPanel(new BorderLayout(8, 8));
        bottomPanel.add(new JScrollPane(notesArea), BorderLayout.NORTH);
        bottomPanel.add(new JScrollPane(moyennesTable), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);
    }

    public void setStudents(List<Student> etudiants) {
        studentCombo.removeAllItems();
        for (Student etudiant : etudiants) {
            studentCombo.addItem(new StudentItem(etudiant.getId(),
                    etudiant.getPrenom() + " " + etudiant.getNom()));
        }
    }

    public int getSelectedStudentId() {
        StudentItem item = (StudentItem) studentCombo.getSelectedItem();
        return item == null ? -1 : item.id;
    }

    public String getMatiereInput() {
        return matiereField.getText().trim();
    }

    public String getNoteInput() {
        return noteField.getText().trim();
    }

    public void clearForm() {
        matiereField.setText("");
        noteField.setText("");
    }

    public void showNotes(Student etudiant) {
        StringBuilder builder = new StringBuilder();
        builder.append("Notes de ")
                .append(etudiant.getPrenom())
                .append(" ")
                .append(etudiant.getNom())
                .append("\n\n");

        Map<String, Double> notes = etudiant.getNotes();
        if (notes.isEmpty()) {
            builder.append("Aucune note enregistree.");
        } else {
            for (Map.Entry<String, Double> entry : notes.entrySet()) {
                builder.append(entry.getKey())
                        .append(": ")
                        .append(String.format("%.2f/20", entry.getValue()))
                        .append("\n");
            }
            builder.append("\nMoyenne generale: ")
                    .append(String.format("%.2f/20", etudiant.getMoyenne()));
        }
        notesArea.setText(builder.toString());
    }

    public void showMoyennes(List<Student> etudiants) {
        moyennesModel.setRowCount(0);
        for (Student etudiant : etudiants) {
            moyennesModel.addRow(new Object[]{
                    etudiant.getId(),
                    etudiant.getPrenom(),
                    etudiant.getNom(),
                    String.format("%.2f", etudiant.getMoyenne())
            });
        }
    }

    public void showMessage(String message) {
        JOptionPane.showMessageDialog(this, message, "Information", JOptionPane.INFORMATION_MESSAGE);
    }

    public void showSuccess(String message) {
        JOptionPane.showMessageDialog(this, message, "Succes", JOptionPane.INFORMATION_MESSAGE);
    }

    public void showError(String message) {
        JOptionPane.showMessageDialog(this, message, "Erreur", JOptionPane.ERROR_MESSAGE);
    }

    public void setAddListener(ActionListener listener) {
        addButton.addActionListener(listener);
    }

    public void setShowNotesListener(ActionListener listener) {
        showNotesButton.addActionListener(listener);
    }

    public void setRefreshListener(ActionListener listener) {
        refreshButton.addActionListener(listener);
    }

    private static class StudentItem {
        private final int id;
        private final String label;

        private StudentItem(int id, String label) {
            this.id = id;
            this.label = label;
        }

        @Override
        public String toString() {
            return label;
        }
    }
}
