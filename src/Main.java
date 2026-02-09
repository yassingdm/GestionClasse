import controller.MainController;

/**
 * Point d'entrée de l'application Gestion de Classe
 * 
 * Cette application suit le modèle MVC (Model-View-Controller):
 * - Model: Contient les classes Student et Classe qui représentent les données
 * - View: Contient les interfaces utilisateur pour afficher et collecter les informations
 * - Controller: Contient la logique métier et orchestre les interactions entre Model et View
 * 
 * Fonctionnalités:
 * - Gestion des étudiants (ajouter, modifier, supprimer, afficher)
 * - Gestion des notes (ajouter des notes, calculer des moyennes)
 * - Gestion de la présence (marquer présence/absence, afficher registre)
 * - Affichage des statistiques de la classe
 */
public class Main {
    public static void main(String[] args) {
        javax.swing.SwingUtilities.invokeLater(() -> {
            MainController controller = new MainController();
            controller.demarrer();
        });
    }
}
