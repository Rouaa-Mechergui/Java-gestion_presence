package Controllers;

import Models.*;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

public class MockSeanceEnCoursController implements ISeanceEnCoursController {

    private final Map<String, Etudiant> etudiantsParFingerprint = new HashMap<>();

    public MockSeanceEnCoursController() {
        etudiantsParFingerprint.put("FP001", new Etudiant("E1", "Ahmed", "Ben Ali", "FP001"));
        etudiantsParFingerprint.put("FP002", new Etudiant("E2", "Sara", "Trabelsi", "FP002"));
        etudiantsParFingerprint.put("FP003", new Etudiant("E3", "Youssef", "Jaziri", "FP003"));
    }

    @Override
    public ScanResult traiterScan(Seance seance, String fingerprintId) {
        LocalDateTime now = LocalDateTime.now();

        if (seance == null) return new ScanResult(false, "Séance inexistante", null, null, now);
        if (seance.getEtat() == EtatSeance.CLOTUREE) return new ScanResult(false, "Séance clôturée", null, null, now);
        if (seance.getEtat() == EtatSeance.EN_PAUSE) return new ScanResult(false, "Séance en pause", null, null, now);
        if (fingerprintId == null || fingerprintId.isBlank()) return new ScanResult(false, "Empreinte vide", null, null, now);

        Etudiant e = etudiantsParFingerprint.get(fingerprintId.trim());
        if (e == null) return new ScanResult(false, "Empreinte inconnue", null, null, now);

        Presence p = seance.getPresencesParEtudiantId().get(e.getId());

        // 1) 1er scan => Entrée
        if (p == null) {
            p = new Presence(e);
            p.enregistrerEntree(now);
            seance.getPresencesParEtudiantId().put(e.getId(), p);
            return new ScanResult(true,
                    "✅ " + e.getNom() + " " + e.getPrenom() + " - Entrée enregistrée",
                    e, ScanType.ENTREE, now);
        }

        // 2) Entrée OK et sortie pas encore faite => sortie uniquement si phase SORTIE
        if (p.getHeureEntree() != null && p.getHeureSortie() == null) {

            if (seance.getPhase() != PhaseSeance.SORTIE) {
                return new ScanResult(false,
                        "⛔ Sortie non autorisée maintenant (phase: ENTREE).",
                        e, null, now);
            }

            p.enregistrerSortie(now);
            return new ScanResult(true,
                    "✅ " + e.getNom() + " " + e.getPrenom() + " - Sortie enregistrée",
                    e, ScanType.SORTIE, now);
        }

        return new ScanResult(false, "Scan déjà complet pour cet étudiant", e, null, now);
    }

    @Override
    public void pause(Seance seance) {
        if (seance != null && seance.getEtat() == EtatSeance.EN_COURS) seance.setEtat(EtatSeance.EN_PAUSE);
    }

    @Override
    public void reprendre(Seance seance) {
        if (seance != null && seance.getEtat() == EtatSeance.EN_PAUSE) seance.setEtat(EtatSeance.EN_COURS);
    }

    @Override
    public void arreter(Seance seance) {
        // ✅ Ne clôture pas directement : on passe juste en phase SORTIE
        if (seance != null && seance.getEtat() != EtatSeance.CLOTUREE) {
            seance.setPhase(PhaseSeance.SORTIE);
        }
    }
}
