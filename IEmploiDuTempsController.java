package Controllers;

import Models.Cours;
import Models.Professeur;
import java.util.List;

public interface IEmploiDuTempsController {
    List<Cours> getCoursDuJour(Professeur prof, String jourSemaine);
}

