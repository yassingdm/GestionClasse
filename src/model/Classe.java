package model;

import java.util.ArrayList;
import java.util.List;

/**
 * Modèle représentant une classe d'étudiants
 */
public class Classe {
    private String nomClasse;
    private List<Student> etudiants;
    private int prochainId;

    public Classe(String nomClasse) {
        this.nomClasse = nomClasse;
        this.etudiants = new ArrayList<>();
        this.prochainId = 1;
    }

    // Getters
    public String getNomClasse() {
        return nomClasse;
    }

    public List<Student> getEtudiants() {
        return new ArrayList<>(etudiants);
    }

    // Setters
    public void setNomClasse(String nomClasse) {
        this.nomClasse = nomClasse;
    }

    // Méthodes de gestion des étudiants
    public void ajouterEtudiant(String nom, String prenom, int age) {
        Student etudiant = new Student(prochainId++, nom, prenom, age);
        etudiants.add(etudiant);
    }

    public Student getEtudiant(int id) {
        for (Student etudiant : etudiants) {
            if (etudiant.getId() == id) {
                return etudiant;
            }
        }
        return null;
    }

    public boolean supprimerEtudiant(int id) {
        return etudiants.removeIf(e -> e.getId() == id);
    }

    public int getNombreEtudiants() {
        return etudiants.size();
    }

    public double getMoyenneClasse() {
        if (etudiants.isEmpty()) {
            return 0.0;
        }
        double somme = 0.0;
        for (Student etudiant : etudiants) {
            somme += etudiant.getMoyenne();
        }
        return somme / etudiants.size();
    }

    @Override
    public String toString() {
        return String.format("Classe: %s | Nombre d'étudiants: %d | Moyenne de classe: %.2f",
                nomClasse, etudiants.size(), getMoyenneClasse());
    }
}
