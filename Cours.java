package Models;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

/**
 * Classe représentant un cours
 */
public class Cours {
    private String id;
    private String nomMatiere;

    // ✅ Multi-groupes
    private List<Groupe> groupes = new ArrayList<>();

    private Professeur professeur;
    private String horaire;
    private int dureeMinutes;
    private String salle;
    private int nombreEtudiants;
    private String jourSemaine;

    // Constructeur complet (multi-groupes)
    public Cours(String id, String nomMatiere, List<Groupe> groupes, Professeur professeur,
                String horaire, int dureeMinutes, String salle, int nombreEtudiants, String jourSemaine) {
        this.id = id;
        this.nomMatiere = nomMatiere;
        setGroupes(groupes);
        this.professeur = professeur;
        this.horaire = horaire;
        this.dureeMinutes = dureeMinutes;
        this.salle = salle;
        this.nombreEtudiants = nombreEtudiants;
        this.jourSemaine = jourSemaine;
    }

    // Constructeur simplifié (multi-groupes)
    public Cours(String id, String nomMatiere, List<Groupe> groupes, String horaire, String salle, int nombreEtudiants) {
        this.id = id;
        this.nomMatiere = nomMatiere;
        setGroupes(groupes);
        this.horaire = horaire;
        this.dureeMinutes = 90; // Par défaut 1h30
        this.salle = salle;
        this.nombreEtudiants = nombreEtudiants;
        this.jourSemaine = "";
    }

    // ✅ (Option) constructeur de compatibilité: 1 seul groupe
    public Cours(String id, String nomMatiere, Groupe groupe, Professeur professeur,
                 String horaire, int dureeMinutes, String salle, int nombreEtudiants, String jourSemaine) {
        this(id, nomMatiere, List.of(groupe), professeur, horaire, dureeMinutes, salle, nombreEtudiants, jourSemaine);
    }

    // ✅ Getters
    public String getId() { return id; }
    public String getNomMatiere() { return nomMatiere; }

    public List<Groupe> getGroupes() {
        return Collections.unmodifiableList(groupes);
    }

    // ✅ Compatibilité avec l’ancien code (prend le 1er groupe si existe)
    public Groupe getGroupe() {
        return groupes.isEmpty() ? null : groupes.get(0);
    }

    public Professeur getProfesseur() { return professeur; }
    public String getHoraire() { return horaire; }
    public int getDureeMinutes() { return dureeMinutes; }

    public String getDureeFormatee() {
        int heures = dureeMinutes / 60;
        int minutes = dureeMinutes % 60;
        if (minutes == 0) return heures + "h";
        return heures + "h" + String.format("%02d", minutes);
    }

    public String getSalle() { return salle; }
    public int getNombreEtudiants() { return nombreEtudiants; }
    public String getJourSemaine() { return jourSemaine; }

    // ✅ Helpers pour affichage
    public String getGroupesAsString() {
        return groupes.stream().map(Groupe::getNom).collect(Collectors.joining(" + ")); // [web:1003]
    }

    // Setters
    public void setNomMatiere(String nomMatiere) { this.nomMatiere = nomMatiere; }

    public void setGroupes(List<Groupe> groupes) {
        this.groupes.clear();
        if (groupes != null) this.groupes.addAll(groupes);
    }

    // ✅ Compatibilité: setGroupe remplace la liste par un seul groupe
    public void setGroupe(Groupe groupe) {
        this.groupes.clear();
        if (groupe != null) this.groupes.add(groupe);
    }

    public void setProfesseur(Professeur professeur) { this.professeur = professeur; }
    public void setHoraire(String horaire) { this.horaire = horaire; }
    public void setDureeMinutes(int dureeMinutes) { this.dureeMinutes = dureeMinutes; }
    public void setSalle(String salle) { this.salle = salle; }
    public void setNombreEtudiants(int nombreEtudiants) { this.nombreEtudiants = nombreEtudiants; }
    public void setJourSemaine(String jourSemaine) { this.jourSemaine = jourSemaine; }

    @Override
    public String toString() {
        return nomMatiere + " - " + getGroupesAsString() + " (" + horaire + ", Salle " + salle + ")";
    }
}
