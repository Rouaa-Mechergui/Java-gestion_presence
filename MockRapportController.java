package Controllers;

import Models.*;

import java.time.format.DateTimeFormatter;

public class MockRapportController implements IRapportController {

    @Override
    public RapportSeance genererRapport(Seance seance, String professeurNom) {
        if (seance == null) return null;

        int total = seance.getCours().getNombreEtudiants();
        int presents = 0;

        for (Presence p : seance.getPresencesParEtudiantId().values()) {
            if (p.estPresent()) presents++;
        }

        int absents = Math.max(0, total - presents);

        return new RapportSeance(
                seance.getDebut(),
                professeurNom,
                seance.getCours().getNomMatiere(),
                seance.getCours().getGroupe().getNom(),
                seance.getCours().getGroupe().getNiveau(),
                seance.getDureeMinutes(),
                total,
                presents,
                absents
        );
    }

    @Override
    public String genererTexteRapport(RapportSeance r) {
        if (r == null) return "Aucun rapport.";

        DateTimeFormatter df = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

        return ""
                + "═══════════════════════════════════\n"
                + "RAPPORT DE PRÉSENCE\n"
                + "═══════════════════════════════════\n"
                + "Date : " + r.getDate().format(df) + "\n"
                + "Professeur : " + r.getProfesseurNom() + "\n"
                + "Matière : " + r.getMatiere() + "\n"
                + "Groupe : " + r.getNiveau() + " - " + r.getGroupe() + "\n"
                + "Durée : " + r.getDureeFormatee() + "\n\n"
                + "STATISTIQUES\n"
                + "────────────\n"
                + "Total inscrits : " + r.getTotalInscrits() + "\n"
                + "Présents : " + r.getPresents() + " (" + r.getTauxPresencePourcent() + "%)\n"
                + "Absents : " + r.getAbsents() + " (" + r.getTauxAbsencePourcent() + "%)\n";
    }
}

