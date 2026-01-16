package Models;

import java.time.LocalDateTime;

public class PresentRow {
    private final String etudiantId;
    private final String nomComplet;
    private final LocalDateTime entree;
    private final LocalDateTime sortie;
    private final boolean sortieManuelle;

    public PresentRow(String etudiantId, String nomComplet, LocalDateTime entree, LocalDateTime sortie, boolean sortieManuelle) {
        this.etudiantId = etudiantId;
        this.nomComplet = nomComplet;
        this.entree = entree;
        this.sortie = sortie;
        this.sortieManuelle = sortieManuelle;
    }

    public String getEtudiantId() { return etudiantId; }
    public String getNomComplet() { return nomComplet; }
    public LocalDateTime getEntree() { return entree; }
    public LocalDateTime getSortie() { return sortie; }
    public boolean isSortieManuelle() { return sortieManuelle; }
}

