package view;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionListener;
import java.awt.event.WindowAdapter;
import java.awt.event.WindowEvent;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

/**
 * Fenetre principale avec navigation par cartes.
 */
public class MainFrame extends JFrame {
    public static final String VIEW_HOME = "home";
    public static final String VIEW_STUDENTS = "students";
    public static final String VIEW_GRADES = "grades";
    public static final String VIEW_ATTENDANCE = "attendance";
    public static final String VIEW_STATS = "stats";

    private final CardLayout cardLayout;
    private final JPanel cardPanel;

    private final JButton homeButton;
    private final JButton studentsButton;
    private final JButton gradesButton;
    private final JButton attendanceButton;
    private final JButton statsButton;
    private final JButton exitButton;

    public MainFrame(
            MainMenuView homeView,
            StudentManagementView studentView,
            GradeManagementView gradeView,
            AttendanceView attendanceView,
            StatisticsView statisticsView
    ) {
        super("Gestion de classe");
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE);
        setMinimumSize(new Dimension(1000, 700));
        setLocationRelativeTo(null);
        addWindowListener(new WindowAdapter() {
            @Override
            public void windowClosing(WindowEvent e) {
                demanderFermeture();
            }
        });

        cardLayout = new CardLayout();
        cardPanel = new JPanel(cardLayout);
        cardPanel.add(wrapScrollable(homeView), VIEW_HOME);
        cardPanel.add(wrapScrollable(studentView), VIEW_STUDENTS);
        cardPanel.add(wrapScrollable(gradeView), VIEW_GRADES);
        cardPanel.add(wrapScrollable(attendanceView), VIEW_ATTENDANCE);
        cardPanel.add(wrapScrollable(statisticsView), VIEW_STATS);

        JPanel header = new JPanel(new BorderLayout());
        header.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        JLabel title = new JLabel("Gestion de classe");
        title.setFont(title.getFont().deriveFont(Font.BOLD, 22f));
        header.add(title, BorderLayout.WEST);
        header.add(new JLabel("Interface Swing"), BorderLayout.EAST);

        JPanel navPanel = new JPanel(new GridLayout(0, 1, 8, 8));
        navPanel.setBorder(BorderFactory.createEmptyBorder(16, 16, 16, 16));
        navPanel.setBackground(new Color(245, 245, 245));

        homeButton = new JButton("Accueil");
        studentsButton = new JButton("Etudiants");
        gradesButton = new JButton("Notes");
        attendanceButton = new JButton("Presence");
        statsButton = new JButton("Statistiques");
        exitButton = new JButton("Quitter");

        navPanel.add(homeButton);
        navPanel.add(studentsButton);
        navPanel.add(gradesButton);
        navPanel.add(attendanceButton);
        navPanel.add(statsButton);
        navPanel.add(exitButton);

        JPanel container = new JPanel(new BorderLayout());
        container.add(header, BorderLayout.NORTH);
        container.add(navPanel, BorderLayout.WEST);
        container.add(cardPanel, BorderLayout.CENTER);

        add(container);
    }

    public void showView(String viewId) {
        cardLayout.show(cardPanel, viewId);
    }

    public void setNavigationActions(
            ActionListener onHome,
            ActionListener onStudents,
            ActionListener onGrades,
            ActionListener onAttendance,
            ActionListener onStats,
            ActionListener onExit
    ) {
        homeButton.addActionListener(onHome);
        studentsButton.addActionListener(onStudents);
        gradesButton.addActionListener(onGrades);
        attendanceButton.addActionListener(onAttendance);
        statsButton.addActionListener(onStats);
        exitButton.addActionListener(onExit);
    }

    public void demanderFermeture() {
        int choix = JOptionPane.showConfirmDialog(
                this,
                "Voulez-vous vraiment quitter l'application ?",
                "Confirmation",
                JOptionPane.YES_NO_OPTION
        );
        if (choix == JOptionPane.YES_OPTION) {
            dispose();
        }
    }

    private JScrollPane wrapScrollable(JPanel panel) {
        JScrollPane scrollPane = new JScrollPane(panel);
        scrollPane.setBorder(null);
        return scrollPane;
    }
}
