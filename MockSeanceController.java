package Controllers;

import Models.Cours;
import Models.DataStore;
import Models.EtatSeance;
import Models.Etudiant;
import Models.Presence;
import Models.Seance;

import java.time.LocalDateTime;
import java.util.UUID;

public class MockSeanceController implements ISeanceController {

    @Override
    public Seance demarrerSeance(Cours cours, int dureeMinutes) {
        Seance seance = new Seance(
                UUID.randomUUID().toString(),
                cours,
                LocalDateTime.now(),
                dureeMinutes,
                EtatSeance.EN_COURS
        );

        initPresencesDeDemo(seance);
        return seance;
    }

    private void initPresencesDeDemo(Seance seance) {
        var etudiants = DataStore.getInstance().getEtudiants();
        if (etudiants == null || etudiants.size() < 3) return;

        Etudiant e1 = etudiants.get(0); // présent complet
        Etudiant e2 = etudiants.get(1); // entrée uniquement (sortie manuelle)
        // Etudiant e3 = etudiants.get(2); // non scanné => on ne l'ajoute pas à la map

        LocalDateTime now = LocalDateTime.now();

        Presence p1 = new Presence(e1);
        p1.enregistrerEntree(now.minusMinutes(70));
        p1.enregistrerSortie(now.minusMinutes(10));
        seance.getPresencesParEtudiantId().put(e1.getId(), p1);

        Presence p2 = new Presence(e2);
        p2.enregistrerEntree(now.minusMinutes(60));
        seance.getPresencesParEtudiantId().put(e2.getId(), p2);
    }
}
