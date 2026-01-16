package viewcontrollers;

import java.io.IOException;

import Controllers.ISeanceEnCoursController;
import Controllers.MockSeanceEnCoursController;
import Models.Cours;
import Models.EtatSeance;
import Models.PhaseSeance;
import Models.ScanResult;
import Models.Seance;
import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.util.Duration;

public class VueSeanceEnCoursController {

    @FXML private Label lblMatiere;
    @FXML private Label lblGroupe;
    @FXML private Label lblTimer;

    @FXML private Label lblTotalInscrits;
    @FXML private Label lblPresents;
    @FXML private Label lblAbsents;
    @FXML private Label lblEntrees;
    @FXML private Label lblSorties;

    @FXML private ProgressIndicator scanAnimation;
    @FXML private Label lblScanMessage;
    @FXML private TextField txtFingerprintId;

    @FXML private Button btnPause;
    @FXML private Button btnVerifier;
    @FXML private Button btnArreter;

    private final ISeanceEnCoursController seanceController = new MockSeanceEnCoursController();

    private Seance seance;
    private Timeline timer;
    private int secondsRemaining;

    @FXML
    public void initialize() {
        if (scanAnimation != null) scanAnimation.setProgress(-1);
        if (lblScanMessage != null) lblScanMessage.setText("En attente de scan...");
    }

    public void setSeance(Seance seance) {
        this.seance = seance;
        if (seance == null) return;

        Cours c = seance.getCours();
        if (lblMatiere != null) lblMatiere.setText(c.getNomMatiere());

        // Si Cours multi-groupes: remplace par c.getGroupesAsString()
        if (lblGroupe != null && c.getGroupe() != null) {
            lblGroupe.setText(c.getGroupe().getNom() + " - " + c.getGroupe().getNiveau());
        }

        secondsRemaining = seance.getDureeMinutes() * 60;

        // par défaut (sécurité)
        if (seance.getPhase() == null) seance.setPhase(PhaseSeance.ENTREE);

        startTimer();
        refreshStats();
        refreshButtons();
    }

    private void startTimer() {
        if (timer != null) timer.stop();

        timer = new Timeline(new KeyFrame(Duration.seconds(1), e -> {
            if (seance == null) return;

            // Si pause ou clôturée -> pas de décompte
            if (seance.getEtat() != EtatSeance.EN_COURS) return;

            secondsRemaining = Math.max(0, secondsRemaining - 1);
            if (lblTimer != null) lblTimer.setText("Temps restant : " + formatHHMMSS(secondsRemaining));

            // Fin du temps => passer en phase SORTIE (pas CLOTUREE)
            if (secondsRemaining == 0) {
                seanceController.arreter(seance); // dans ton mock, ça fait setPhase(SORTIE)
                refreshButtons();
                if (lblScanMessage != null) {
                    lblScanMessage.setText("Temps terminé. Phase SORTIE activée : scannez les sorties ou validez manuellement.");
                }
            }
        }));
        timer.setCycleCount(Timeline.INDEFINITE);
        timer.play();

        if (lblTimer != null) lblTimer.setText("Temps restant : " + formatHHMMSS(secondsRemaining));
    }

    private void refreshButtons() {
        if (seance == null) return;

        if (btnPause != null) {
            btnPause.setText(seance.getEtat() == EtatSeance.EN_PAUSE ? "▶ Reprendre" : "⏸ Pause");
        }

        boolean cloturee = seance.getEtat() == EtatSeance.CLOTUREE;
        boolean phaseSortie = seance.getPhase() == PhaseSeance.SORTIE;

        // Pause désactivée si clôturée
        if (btnPause != null) btnPause.setDisable(cloturee);

        // Arrêter = activer la phase sortie (une seule fois)
        if (btnArreter != null) {
            btnArreter.setDisable(cloturee || phaseSortie);
            btnArreter.setText(phaseSortie ? "✅ Phase SORTIE" : "⏹ Fin cours (activer sortie)");
        }

        // (Optionnel) Vérifier présences possible même en phase sortie, mais pas si clôturée
        if (btnVerifier != null) btnVerifier.setDisable(cloturee);
    }

    @FXML
    private void handleSimulerScan() {
        if (seance == null) return;

        String fp = (txtFingerprintId.getText() == null) ? "" : txtFingerprintId.getText().trim();
        if (fp.isEmpty()) {
            if (lblScanMessage != null) lblScanMessage.setText("⚠️ Veuillez saisir un fingerprintId.");
            return;
        }

        // Pause => aucun scan
        if (seance.getEtat() == EtatSeance.EN_PAUSE) {
            if (lblScanMessage != null) lblScanMessage.setText("⏸ Séance en pause : scan refusé.");
            return;
        }

        // Clôturée => aucun scan
        if (seance.getEtat() == EtatSeance.CLOTUREE) {
            if (lblScanMessage != null) lblScanMessage.setText("⛔ Séance clôturée : scan refusé.");
            return;
        }

        // ✅ Le controller traite:
        // - Phase ENTREE : entrée ok, sortie refusée
        // - Phase SORTIE : sortie ok
        ScanResult r = seanceController.traiterScan(seance, fp);
        if (lblScanMessage != null) lblScanMessage.setText(r.getMessage());
        refreshStats();
        refreshButtons();
    }

    @FXML
    private void handlePause() {
        if (seance == null) return;

        if (seance.getEtat() == EtatSeance.EN_COURS) seanceController.pause(seance);
        else if (seance.getEtat() == EtatSeance.EN_PAUSE) seanceController.reprendre(seance);

        refreshButtons();
    }

    @FXML
    private void handleArreterCours() {
        if (seance == null) return;

        // ✅ Ici on ne clôture pas : on active seulement la phase sortie
        seanceController.arreter(seance);
        refreshButtons();

        if (lblScanMessage != null) {
            lblScanMessage.setText("Fin du cours : phase SORTIE activée. Scannez les sorties ou validez manuellement.");
        }
    }

    @FXML
    private void handleVerifierPresences() {
        if (seance == null) return;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/fxml/VueVerificationPresence.fxml"));
            Parent root = loader.load();

            VueVerificationPresenceController controller = loader.getController();
            controller.setSeance(seance);

            Stage stage = (Stage) lblMatiere.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Vérification des présences");
            stage.setMaximized(true);

        } catch (IOException e) {
            e.printStackTrace();
            if (lblScanMessage != null) lblScanMessage.setText("Erreur ouverture vérification.");
        }
    }

    private void refreshStats() {
        if (seance == null) return;

        int total = seance.getCours().getNombreEtudiants();
        int entrees = 0;
        int sorties = 0;
        int presents = 0;

        boolean phaseSortie = seance.getPhase() == Models.PhaseSeance.SORTIE;

        for (var p : seance.getPresencesParEtudiantId().values()) {
            if (p.getHeureEntree() != null) entrees++;

            // ✅ Avant "Arrêter" (phase ENTREE) => on force sorties=0 à l'affichage
            if (phaseSortie) {
                if (p.getHeureSortie() != null || p.isSortieValideeManuellement()) sorties++;
                if (p.estPresent()) presents++;
            }
        }

        // ✅ Avant la phase SORTIE, personne n'est "présent" au sens entrée+sortie
        if (!phaseSortie) {
            presents = 0;
            sorties = 0;
        }

        int absents = Math.max(0, total - presents);

        lblTotalInscrits.setText("Total inscrits : " + total);

        int pctP = (total == 0) ? 0 : (int) Math.round((presents * 100.0) / total);
        int pctA = (total == 0) ? 0 : 100 - pctP;

        lblPresents.setText("Présents : " + presents + " (" + pctP + "%)");
        lblAbsents.setText("Absents : " + absents + " (" + pctA + "%)");
        lblEntrees.setText("Entrées scannées : " + entrees);
        lblSorties.setText("Sorties scannées : " + sorties);
    }

    private String formatHHMMSS(int totalSeconds) {
        int h = totalSeconds / 3600;
        int m = (totalSeconds % 3600) / 60;
        int s = totalSeconds % 60;
        return String.format("%02d:%02d:%02d", h, m, s);
    }
}
