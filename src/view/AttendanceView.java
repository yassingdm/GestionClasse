package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableModel;
import model.Student;

/**
 * Vue pour la gestion de la presence
 */
public class AttendanceView extends JPanel {
    private final JComboBox<StudentItem> studentCombo;
    private final JButton presentButton;
    private final JButton absentButton;
    private final JButton refreshButton;
    private final DefaultTableModel registreModel;
    private final JTable registreTable;

    public AttendanceView() {
        setLayout(new BorderLayout(16, 16));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JLabel title = new JLabel("Gestion de la presence");
        add(title, BorderLayout.NORTH);

        JPanel actionsPanel = new JPanel(new GridLayout(2, 2, 8, 8));
        actionsPanel.add(new JLabel("Etudiant"));
        actionsPanel.add(new JLabel("Actions"));

        studentCombo = new JComboBox<>();
        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        presentButton = new JButton("Marquer present");
        absentButton = new JButton("Marquer absent");
        refreshButton = new JButton("Rafraichir");
        buttonsPanel.add(presentButton);
        buttonsPanel.add(absentButton);
        buttonsPanel.add(refreshButton);

        actionsPanel.add(studentCombo);
        actionsPanel.add(buttonsPanel);
        add(actionsPanel, BorderLayout.CENTER);

        registreModel = new DefaultTableModel(
                new Object[]{"ID", "Prenom", "Nom", "Presences", "Absences", "Taux"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        registreTable = new JTable(registreModel);
        add(new JScrollPane(registreTable), BorderLayout.SOUTH);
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

    public void setRegistre(List<Student> etudiants) {
        registreModel.setRowCount(0);
        for (Student etudiant : etudiants) {
            registreModel.addRow(new Object[]{
                    etudiant.getId(),
                    etudiant.getPrenom(),
                    etudiant.getNom(),
                    etudiant.getPresences(),
                    etudiant.getAbsences(),
                    String.format("%.1f%%", etudiant.getTauxPresence())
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

    public void setMarkPresentListener(ActionListener listener) {
        presentButton.addActionListener(listener);
    }

    public void setMarkAbsentListener(ActionListener listener) {
        absentButton.addActionListener(listener);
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
