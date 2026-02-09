package model;

import java.util.HashMap;
import java.util.Map;

/**
 * Modèle représentant un étudiant
 */
public class Student {
    private final int id;
    private String nom;
    private String prenom;
    private int age;
    private final Map<String, Double> notes;
    private int presences;
    private int absences;

    public Student(int id, String nom, String prenom, int age) {
        this.id = id;
        this.nom = nom;
        this.prenom = prenom;
        this.age = age;
        this.notes = new HashMap<>();
        this.presences = 0;
        this.absences = 0;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getNom() {
        return nom;
    }

    public String getPrenom() {
        return prenom;
    }

    public int getAge() {
        return age;
    }

    public Map<String, Double> getNotes() {
        return notes;
    }

    public int getPresences() {
        return presences;
    }

    public int getAbsences() {
        return absences;
    }

    // Setters
    public void setNom(String nom) {
        this.nom = nom;
    }

    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    public void setAge(int age) {
        this.age = age;
    }

    // Méthodes pour gérer les notes
    public void ajouterNote(String matiere, double note) {
        notes.put(matiere, note);
    }

    public Double getNote(String matiere) {
        return notes.get(matiere);
    }

    public double getMoyenne() {
        if (notes.isEmpty()) {
            return 0.0;
        }
        double somme = 0.0;
        for (double note : notes.values()) {
            somme += note;
        }
        return somme / notes.size();
    }

    // Méthodes pour gérer la présence
    public void marquerPresence() {
        presences++;
    }

    public void marquerAbsence() {
        absences++;
    }

    public double getTauxPresence() {
        int total = presences + absences;
        if (total == 0) {
            return 100.0;
        }
        return (presences * 100.0) / total;
    }

    @Override
    public String toString() {
        return String.format("ID: %d | %s %s | Age: %d | Moyenne: %.2f | Taux de présence: %.1f%%",
                id, prenom, nom, age, getMoyenne(), getTauxPresence());
    }
}
