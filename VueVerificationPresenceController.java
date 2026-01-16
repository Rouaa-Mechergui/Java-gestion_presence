package viewcontrollers;

import Controllers.IVerificationPresenceController;
import Controllers.MockVerificationPresenceController;
import Models.AbsentRow;
import Models.PresentRow;
import Models.Seance;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.format.DateTimeFormatter;

public class VueVerificationPresenceController {

    @FXML private Label lblCountPresents;
    @FXML private Label lblCountAbsents;
    @FXML private ListView<PresentRow> lvPresents;
    @FXML private ListView<AbsentRow> lvAbsents;

    private final IVerificationPresenceController controller = new MockVerificationPresenceController();
    private Seance seance;

    private final DateTimeFormatter timeFmt = DateTimeFormatter.ofPattern("HH:mm");

    @FXML
    public void initialize() {

        lvPresents.setCellFactory(list -> new ListCell<>() {
            @Override
            protected void updateItem(PresentRow item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                    return;
                }

                String entree = item.getEntree() == null ? "--:--" : item.getEntree().format(timeFmt);
                String sortie = item.getSortie() == null ? "--:--" : item.getSortie().format(timeFmt);

                setText(item.getNomComplet()
                        + " | Entrée: " + entree
                        + " | Sortie: " + sortie
                        + (item.isSortieManuelle() ? " (manuel)" : ""));
            }
        });

        lvAbsents.setCellFactory(list -> new ListCell<>() {
            private final Button btnValider = new Button("Valider sortie manuelle");

            {
                btnValider.setOnAction(e -> {
                    AbsentRow row = getItem();
                    if (row == null || seance == null) return;

                    controller.validerSortieManuelle(seance, row.getEtudiantId());
                    refreshLists();
                });
            }

            @Override
            protected void updateItem(AbsentRow item, boolean empty) {
                super.updateItem(item, empty);

                if (empty || item == null) {
                    setText(null);
                    setGraphic(null);
                    return;
                }

                if (item.getStatut() == AbsentRow.StatutAbsence.NON_SCANNE) {
                    setText(item.getNomComplet() + " | Statut: Non scanné");
                    setGraphic(null);
                } else {
                    String entree = item.getEntreeSiExiste() == null ? "--:--" : item.getEntreeSiExiste().format(timeFmt);
                    setText(item.getNomComplet() + " | Statut: Entrée uniquement (" + entree + ")");
                    btnValider.setDisable(!item.isValiderSortiePossible());
                    setGraphic(btnValider);
                }
            }
        });
    }

    public void setSeance(Seance seance) {
        this.seance = seance;
        refreshLists();
    }

    private void refreshLists() {
        var presents = controller.getPresents(seance);
        var absents = controller.getAbsents(seance);

        lvPresents.setItems(FXCollections.observableArrayList(presents));
        lvAbsents.setItems(FXCollections.observableArrayList(absents));

        lblCountPresents.setText("✅ PRÉSENTS (" + presents.size() + ")");
        lblCountAbsents.setText("❌ ABSENTS (" + absents.size() + ")");
    }

    @FXML
    private void handleRetour() {
        if (seance == null) return;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/fxml/VueSeanceEnCours.fxml"));
            Parent root = loader.load();

            VueSeanceEnCoursController controllerSeance = loader.getController();
            controllerSeance.setSeance(seance); // <-- repasser la même séance

            Stage stage = (Stage) lvPresents.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Séance en cours");
            stage.setMaximized(true);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void handleGenererRapport() {
        if (seance == null) return;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/fxml/VueRapport.fxml"));
            Parent root = loader.load();

            VueRapportController controllerRapport = loader.getController();
            controllerRapport.setContext(seance, seance.getCours().getProfesseur().getNomComplet());

            Stage stage = (Stage) lvPresents.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Rapport de présence");
            stage.setMaximized(true);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
