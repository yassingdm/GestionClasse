package controller;

import model.Classe;
import view.*;

/**
 * Contrôleur principal qui orchestre l'application
 */
public class MainController {
    private Classe classe;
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
        StudentManagementView studentView = new StudentManagementView(mainMenuView.getScanner());
        GradeManagementView gradeView = new GradeManagementView(mainMenuView.getScanner());
        AttendanceView attendanceView = new AttendanceView(mainMenuView.getScanner());
        statisticsView = new StatisticsView();

        // Initialisation des contrôleurs
        studentController = new StudentController(classe, studentView);
        gradeController = new GradeController(classe, gradeView);
        attendanceController = new AttendanceController(classe, attendanceView);
    }

    public void demarrer() {
        afficherBienvenue();
        
        boolean continuer = true;
        while (continuer) {
            mainMenuView.afficherMenuPrincipal();
            int choix = mainMenuView.lireChoix();

            switch (choix) {
                case 1:
                    studentController.gererEtudiants();
                    break;
                case 2:
                    gradeController.gererNotes();
                    break;
                case 3:
                    attendanceController.gererPresence();
                    break;
                case 4:
                    statisticsView.afficherStatistiques(classe);
                    mainMenuView.pause();
                    break;
                case 5:
                    continuer = false;
                    afficherAuRevoir();
                    break;
                default:
                    mainMenuView.afficherErreur("Option invalide. Veuillez choisir entre 1 et 5.");
            }
        }
    }

    private void afficherBienvenue() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║                                            ║");
        System.out.println("║    Bienvenue dans GESTION DE CLASSE        ║");
        System.out.println("║    Application MVC en Java                 ║");
        System.out.println("║                                            ║");
        System.out.println("╚════════════════════════════════════════════╝");
    }

    private void afficherAuRevoir() {
        System.out.println("\n╔════════════════════════════════════════════╗");
        System.out.println("║                                            ║");
        System.out.println("║    Merci d'avoir utilisé                   ║");
        System.out.println("║    GESTION DE CLASSE                       ║");
        System.out.println("║    À bientôt!                              ║");
        System.out.println("║                                            ║");
        System.out.println("╚════════════════════════════════════════════╝\n");
    }
}
