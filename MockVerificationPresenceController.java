package Controllers;

import Models.*;

import java.time.LocalDateTime;
import java.util.*;

public class MockVerificationPresenceController implements IVerificationPresenceController {

    @Override
    public List<PresentRow> getPresents(Seance seance) {
        List<PresentRow> out = new ArrayList<>();
        if (seance == null) return out;

        for (Presence p : seance.getPresencesParEtudiantId().values()) {
            if (p != null && p.estPresent()) {
                Etudiant e = p.getEtudiant();
                out.add(new PresentRow(
                        e.getId(),
                        e.getNomComplet(),
                        p.getHeureEntree(),
                        p.getHeureSortie(),
                        p.isSortieValideeManuellement()
                ));
            }
        }

        out.sort(Comparator.comparing(PresentRow::getNomComplet, String.CASE_INSENSITIVE_ORDER));
        return out;
    }

    @Override
    public List<AbsentRow> getAbsents(Seance seance) {
        List<AbsentRow> out = new ArrayList<>();
        if (seance == null) return out;

        // 1) Entrée uniquement (dans la map)
        for (Presence p : seance.getPresencesParEtudiantId().values()) {
            if (p == null) continue;

            if (p.getHeureEntree() != null && p.getHeureSortie() == null) {
                Etudiant e = p.getEtudiant();
                out.add(new AbsentRow(
                        e.getId(),
                        e.getNomComplet(),
                        AbsentRow.StatutAbsence.ENTREE_UNIQUEMENT,
                        p.getHeureEntree()
                ));
            }
        }

        // 2) Non scanné (dans DataStore mais pas dans la map)
        Set<String> idsDejaDansMap = seance.getPresencesParEtudiantId().keySet();

        for (Etudiant e : DataStore.getInstance().getEtudiants()) {
            if (e == null) continue;

            if (!idsDejaDansMap.contains(e.getId())) {
                out.add(new AbsentRow(
                        e.getId(),
                        e.getNomComplet(),
                        AbsentRow.StatutAbsence.NON_SCANNE,
                        null
                ));
            }
        }

        out.sort(Comparator
                .comparing((AbsentRow a) -> a.getStatut().name())
                .thenComparing(AbsentRow::getNomComplet, String.CASE_INSENSITIVE_ORDER));

        return out;
    }

    @Override
    public void validerSortieManuelle(Seance seance, String etudiantId) {
        if (seance == null || etudiantId == null) return;

        Presence p = seance.getPresencesParEtudiantId().get(etudiantId);
        if (p == null) return;

        // Valider sortie uniquement si entrée existe et sortie absente
        if (p.getHeureEntree() != null && p.getHeureSortie() == null) {
            p.validerSortieManuelle(LocalDateTime.now());
        }
    }
}
