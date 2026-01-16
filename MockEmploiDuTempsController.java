package Controllers;

import Models.Cours;
import Models.DataStore;
import Models.Professeur;

import java.util.List;
import java.util.stream.Collectors;

public class MockEmploiDuTempsController implements IEmploiDuTempsController {

    @Override
    public List<Cours> getCoursDuJour(Professeur prof, String jourSemaine) {
        if (prof == null) return List.of();
        String j = (jourSemaine == null) ? "" : jourSemaine.trim();

        return DataStore.getInstance().getCours().stream()
                .filter(c -> c.getProfesseur() != null && c.getProfesseur().getId().equals(prof.getId()))
                .filter(c -> c.getJourSemaine() != null && c.getJourSemaine().equalsIgnoreCase(j))
                .collect(Collectors.toList());
    }
}
