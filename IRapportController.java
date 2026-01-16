package Controllers;

import Models.RapportSeance;
import Models.Seance;

public interface IRapportController {
    RapportSeance genererRapport(Seance seance, String professeurNom);
    String genererTexteRapport(RapportSeance rapport);
}

