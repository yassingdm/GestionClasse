package controller;

import model.Classe;
import view.*;
import javax.swing.UIManager;
import javax.swing.UnsupportedLookAndFeelException;

/**
 * Contrôleur principal qui orchestre l'application
 */
public class MainController {
    private Classe classe;
    private MainFrame mainFrame;
    private MainMenuView mainMenuView;
    private StudentController studentController;
    private GradeController gradeController;
    private AttendanceController attendanceController;
    private StatisticsView statisticsView;

    public MainController() {
        // Initialisation du modèle
        classe = new Classe("Classe 2026");

        // Initialisation des vues
        mainMenuView = new MainMenuView();
        StudentManagementView studentView = new StudentManagementView();
        GradeManagementView gradeView = new GradeManagementView();
        AttendanceView attendanceView = new AttendanceView();
        statisticsView = new StatisticsView();
        mainFrame = new MainFrame(mainMenuView, studentView, gradeView, attendanceView, statisticsView);

        // Initialisation des contrôleurs
        studentController = new StudentController(classe, studentView);
        gradeController = new GradeController(classe, gradeView);
        attendanceController = new AttendanceController(classe, attendanceView);
    }

    public void demarrer() {
        installerLookAndFeel();

        mainFrame.setNavigationActions(
            e -> {
                mainMenuView.updateSummary(classe);
                mainFrame.showView(MainFrame.VIEW_HOME);
            },
            e -> {
                studentController.refresh();
                mainFrame.showView(MainFrame.VIEW_STUDENTS);
            },
            e -> {
                gradeController.refresh();
                mainFrame.showView(MainFrame.VIEW_GRADES);
            },
            e -> {
                attendanceController.refresh();
                mainFrame.showView(MainFrame.VIEW_ATTENDANCE);
            },
            e -> {
                statisticsView.updateStatistics(classe);
                mainFrame.showView(MainFrame.VIEW_STATS);
            },
            e -> mainFrame.demanderFermeture()
        );

        mainMenuView.updateSummary(classe);
        mainFrame.showView(MainFrame.VIEW_HOME);
        mainFrame.setVisible(true);
    }

    private void installerLookAndFeel() {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (ClassNotFoundException | InstantiationException | IllegalAccessException
                | UnsupportedLookAndFeelException e) {
            // Fallback silencieux vers le Look & Feel par défaut
        }
    }
}
