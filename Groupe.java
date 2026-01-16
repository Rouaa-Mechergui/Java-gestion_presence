package Models;

/**
 * Classe représentant un groupe d'étudiants
 */
public class Groupe {
    private String id;
    private String nom;
    private String niveau;
    private int nombreEtudiants;
    
    // Constructeur
    public Groupe(String id, String nom, String niveau, int nombreEtudiants) {
        this.id = id;
        this.nom = nom;
        this.niveau = niveau;
        this.nombreEtudiants = nombreEtudiants;
    }
    
    // Getters
    public String getId() {
        return id;
    }
    
    public String getNom() {
        return nom;
    }
    
    public String getNiveau() {
        return niveau;
    }
    
    public int getNombreEtudiants() {
        return nombreEtudiants;
    }
    
    // Setters
    public void setNom(String nom) {
        this.nom = nom;
    }
    
    public void setNiveau(String niveau) {
        this.niveau = niveau;
    }
    
    public void setNombreEtudiants(int nombreEtudiants) {
        this.nombreEtudiants = nombreEtudiants;
    }
    
    @Override
    public String toString() {
        return nom + " (" + niveau + ")";
    }
}