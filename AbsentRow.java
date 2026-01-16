package Models;

import java.time.LocalDateTime;

public class AbsentRow {
    public enum StatutAbsence {
        NON_SCANNE,
        ENTREE_UNIQUEMENT
    }

    private final String etudiantId;
    private final String nomComplet;
    private final StatutAbsence statut;
    private final LocalDateTime entreeSiExiste;

    public AbsentRow(String etudiantId, String nomComplet, StatutAbsence statut, LocalDateTime entreeSiExiste) {
        this.etudiantId = etudiantId;
        this.nomComplet = nomComplet;
        this.statut = statut;
        this.entreeSiExiste = entreeSiExiste;
    }

    public String getEtudiantId() { return etudiantId; }
    public String getNomComplet() { return nomComplet; }
    public StatutAbsence getStatut() { return statut; }
    public LocalDateTime getEntreeSiExiste() { return entreeSiExiste; }

    public boolean isValiderSortiePossible() {
        return statut == StatutAbsence.ENTREE_UNIQUEMENT;
    }
}

