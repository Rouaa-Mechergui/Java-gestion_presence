package Controllers;

import Models.ScanResult;
import Models.Seance;

public interface ISeanceEnCoursController {
    ScanResult traiterScan(Seance seance, String fingerprintId);
    void pause(Seance seance);
    void reprendre(Seance seance);
    void arreter(Seance seance);
}

