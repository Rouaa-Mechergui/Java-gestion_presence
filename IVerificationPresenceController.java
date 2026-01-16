package Controllers;

import Models.AbsentRow;
import Models.PresentRow;
import Models.Seance;

import java.util.List;

public interface IVerificationPresenceController {
    List<PresentRow> getPresents(Seance seance);
    List<AbsentRow> getAbsents(Seance seance);

    void validerSortieManuelle(Seance seance, String etudiantId);
}
