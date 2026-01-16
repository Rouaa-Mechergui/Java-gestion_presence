package Controllers;

import Models.Cours;
import Models.Seance;

public interface ISeanceController {
    Seance demarrerSeance(Cours cours, int dureeMinutes);
}
