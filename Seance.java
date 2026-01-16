package Models;

import java.time.LocalDateTime;
import java.util.LinkedHashMap;
import java.util.Map;

public class Seance {
    private final String id;
    private final Cours cours;
    private final LocalDateTime debut;
    private LocalDateTime fin;

    private int dureeMinutes;
    private EtatSeance etat;

    // ✅ Phase de la séance (début: entrée, fin: sortie)
    private PhaseSeance phase = PhaseSeance.ENTREE;

    // clé = etudiantId
    private final Map<String, Presence> presencesParEtudiantId = new LinkedHashMap<>();

    public Seance(String id, Cours cours, LocalDateTime debut, int dureeMinutes, EtatSeance etat) {
        this.id = id;
        this.cours = cours;
        this.debut = debut;
        this.dureeMinutes = dureeMinutes;
        this.etat = etat;
        this.phase = PhaseSeance.ENTREE;
    }

    public String getId() { return id; }
    public Cours getCours() { return cours; }
    public LocalDateTime getDebut() { return debut; }
    public LocalDateTime getFin() { return fin; }
    public int getDureeMinutes() { return dureeMinutes; }

    public EtatSeance getEtat() { return etat; }
    public void setEtat(EtatSeance etat) { this.etat = etat; }

    public PhaseSeance getPhase() { return phase; }
    public void setPhase(PhaseSeance phase) { this.phase = phase; }

    public Map<String, Presence> getPresencesParEtudiantId() { return presencesParEtudiantId; }

    // ✅ Quand tu clôtures, on passe forcément en phase SORTIE (sécurité)
    public void cloturer(LocalDateTime fin) {
        this.fin = fin;
        this.phase = PhaseSeance.SORTIE;
        this.etat = EtatSeance.CLOTUREE;
    }
}
