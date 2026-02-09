package view;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;
import model.Student;

/**
 * Vue pour la gestion des étudiants
 */
public class StudentManagementView extends JPanel {
    private final JTextField nomField;
    private final JTextField prenomField;
    private final JTextField ageField;
    private final JButton addButton;
    private final JButton updateButton;
    private final JButton deleteButton;
    private final JButton refreshButton;
    private final JTable table;
    private final DefaultTableModel tableModel;

    public StudentManagementView() {
        setLayout(new BorderLayout(16, 16));
        setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));

        JLabel title = new JLabel("Gestion des etudiants");
        add(title, BorderLayout.NORTH);

        JPanel formPanel = new JPanel(new GridLayout(2, 4, 8, 8));
        formPanel.add(new JLabel("Nom"));
        formPanel.add(new JLabel("Prenom"));
        formPanel.add(new JLabel("Age"));
        formPanel.add(new JLabel("Actions"));

        nomField = new JTextField();
        prenomField = new JTextField();
        ageField = new JTextField();

        JPanel buttonsPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 0));
        addButton = new JButton("Ajouter");
        updateButton = new JButton("Modifier");
        deleteButton = new JButton("Supprimer");
        refreshButton = new JButton("Rafraichir");
        buttonsPanel.add(addButton);
        buttonsPanel.add(updateButton);
        buttonsPanel.add(deleteButton);
        buttonsPanel.add(refreshButton);

        formPanel.add(nomField);
        formPanel.add(prenomField);
        formPanel.add(ageField);
        formPanel.add(buttonsPanel);

        add(formPanel, BorderLayout.CENTER);

        tableModel = new DefaultTableModel(
                new Object[]{"ID", "Prenom", "Nom", "Age", "Moyenne", "Presence"},
                0
        ) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false;
            }
        };
        table = new JTable(tableModel);
        add(new JScrollPane(table), BorderLayout.SOUTH);
    }

    public void setStudents(List<Student> etudiants) {
        tableModel.setRowCount(0);
        for (Student etudiant : etudiants) {
            tableModel.addRow(new Object[]{
                    etudiant.getId(),
                    etudiant.getPrenom(),
                    etudiant.getNom(),
                    etudiant.getAge(),
                    String.format("%.2f", etudiant.getMoyenne()),
                    String.format("%.1f%%", etudiant.getTauxPresence())
            });
        }
    }

    public String getNomInput() {
        return nomField.getText().trim();
    }

    public String getPrenomInput() {
        return prenomField.getText().trim();
    }

    public String getAgeInput() {
        return ageField.getText().trim();
    }

    public int getSelectedStudentId() {
        int row = table.getSelectedRow();
        if (row < 0) {
            return -1;
        }
        Object value = tableModel.getValueAt(row, 0);
        if (value == null) {
            return -1;
        }
        if (value instanceof Integer) {
            return (int) value;
        }
        return Integer.parseInt(value.toString());
    }

    public void clearForm() {
        nomField.setText("");
        prenomField.setText("");
        ageField.setText("");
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

    public boolean confirmAction(String message) {
        int choix = JOptionPane.showConfirmDialog(this, message, "Confirmation", JOptionPane.YES_NO_OPTION);
        return choix == JOptionPane.YES_OPTION;
    }

    public void setAddListener(ActionListener listener) {
        addButton.addActionListener(listener);
    }

    public void setUpdateListener(ActionListener listener) {
        updateButton.addActionListener(listener);
    }

    public void setDeleteListener(ActionListener listener) {
        deleteButton.addActionListener(listener);
    }

    public void setRefreshListener(ActionListener listener) {
        refreshButton.addActionListener(listener);
    }
}
