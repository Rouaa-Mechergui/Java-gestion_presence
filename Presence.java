package Models;

import java.time.LocalDateTime;

public class Presence {
    private final Etudiant etudiant;
    private LocalDateTime heureEntree;
    private LocalDateTime heureSortie;
    private boolean sortieValideeManuellement;

    public Presence(Etudiant etudiant) {
        this.etudiant = etudiant;
    }

    public Etudiant getEtudiant() { return etudiant; }
    public LocalDateTime getHeureEntree() { return heureEntree; }
    public LocalDateTime getHeureSortie() { return heureSortie; }
    public boolean isSortieValideeManuellement() { return sortieValideeManuellement; }

    public void enregistrerEntree(LocalDateTime t) { this.heureEntree = t; }
    public void enregistrerSortie(LocalDateTime t) { this.heureSortie = t; }
    public void validerSortieManuelle(LocalDateTime t) {
        this.heureSortie = t;
        this.sortieValideeManuellement = true;
    }

    public boolean estPresent() {
        return heureEntree != null && (heureSortie != null || sortieValideeManuellement);
    }
}
