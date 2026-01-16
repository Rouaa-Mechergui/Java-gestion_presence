package Models;

import java.time.LocalDateTime;

public class RapportSeance {
    private final LocalDateTime date;
    private final String professeurNom;
    private final String matiere;
    private final String groupe;
    private final String niveau;
    private final int dureeMinutes;

    private final int totalInscrits;
    private final int presents;
    private final int absents;

    public RapportSeance(LocalDateTime date, String professeurNom, String matiere,
                         String groupe, String niveau, int dureeMinutes,
                         int totalInscrits, int presents, int absents) {
        this.date = date;
        this.professeurNom = professeurNom;
        this.matiere = matiere;
        this.groupe = groupe;
        this.niveau = niveau;
        this.dureeMinutes = dureeMinutes;
        this.totalInscrits = totalInscrits;
        this.presents = presents;
        this.absents = absents;
    }

    public LocalDateTime getDate() { return date; }
    public String getProfesseurNom() { return professeurNom; }
    public String getMatiere() { return matiere; }
    public String getGroupe() { return groupe; }
    public String getNiveau() { return niveau; }
    public int getDureeMinutes() { return dureeMinutes; }

    public int getTotalInscrits() { return totalInscrits; }
    public int getPresents() { return presents; }
    public int getAbsents() { return absents; }

    public int getTauxPresencePourcent() {
        if (totalInscrits == 0) return 0;
        return (int) Math.round((presents * 100.0) / totalInscrits);
    }

    public int getTauxAbsencePourcent() {
        if (totalInscrits == 0) return 0;
        return 100 - getTauxPresencePourcent();
    }

    public String getDureeFormatee() {
        int h = dureeMinutes / 60;
        int m = dureeMinutes % 60;
        if (m == 0) return h + "h";
        return h + "h" + String.format("%02d", m);
    }
}

