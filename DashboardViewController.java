package viewcontrollers;

import Controllers.IEmploiDuTempsController;
import Controllers.MockEmploiDuTempsController;
import Models.Cours;
import Models.Professeur;
import javafx.beans.property.SimpleIntegerProperty;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.stage.Stage;

import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.time.format.TextStyle;
import java.util.List;
import java.util.Locale;

public class DashboardViewController {

    @FXML private Label lblProfesseur;
    @FXML private Label lblEmail;
    @FXML private Label lblDate;

    @FXML private TableView<Cours> tvCours;
    @FXML private TableColumn<Cours, String> colMatiere;
    @FXML private TableColumn<Cours, String> colGroupe;
    @FXML private TableColumn<Cours, String> colSalle;
    @FXML private TableColumn<Cours, String> colHoraire;
    @FXML private TableColumn<Cours, String> colJour;
    @FXML private TableColumn<Cours, Integer> colDuree;

    @FXML private javafx.scene.layout.VBox vboxNoCours;
    @FXML private Button btnConfigurer;

    private Professeur professeur;
    private final IEmploiDuTempsController edtController = new MockEmploiDuTempsController();

    @FXML
    public void initialize() {
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("EEEE dd MMMM yyyy", Locale.FRENCH);
        if (lblDate != null) lblDate.setText(LocalDate.now().format(fmt));

        colMatiere.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue() == null ? "" : cell.getValue().getNomMatiere()));

        // ✅ Multi-groupes
        colGroupe.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue() == null ? "" : cell.getValue().getGroupesAsString()));

        colSalle.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue() == null ? "" : cell.getValue().getSalle()));

        colHoraire.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue() == null ? "" : cell.getValue().getHoraire()));

        colJour.setCellValueFactory(cell ->
                new SimpleStringProperty(cell.getValue() == null ? "" : cell.getValue().getJourSemaine()));

        colDuree.setCellValueFactory(cell ->
                new SimpleIntegerProperty(cell.getValue() == null ? 0 : cell.getValue().getDureeMinutes()).asObject());

        tvCours.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);

        if (btnConfigurer != null) {
            btnConfigurer.setDisable(true);
            tvCours.getSelectionModel().selectedItemProperty().addListener((obs, oldV, newV) ->
                    btnConfigurer.setDisable(newV == null)
            );
        }
    }

    public void setProfesseur(Professeur professeur) {
        this.professeur = professeur;
        refreshProfesseurUI();
        chargerCoursDuJour();
    }

    private void refreshProfesseurUI() {
        if (professeur == null) return;
        if (lblProfesseur != null) lblProfesseur.setText(professeur.getNomComplet());
        if (lblEmail != null) lblEmail.setText(professeur.getEmail());
    }

    private void chargerCoursDuJour() {
        if (professeur == null) return;

        String jour = LocalDate.now().getDayOfWeek().getDisplayName(TextStyle.FULL, Locale.FRENCH);
        List<Cours> coursDuJour = edtController.getCoursDuJour(professeur, jour);

        tvCours.setItems(FXCollections.observableArrayList(coursDuJour));

        boolean empty = (coursDuJour == null || coursDuJour.isEmpty());
        if (vboxNoCours != null) {
            vboxNoCours.setVisible(empty);
            vboxNoCours.setManaged(empty);
        }
        tvCours.setVisible(!empty);
        tvCours.setManaged(!empty);

        if (btnConfigurer != null) btnConfigurer.setDisable(empty);
    }

    @FXML
    private void handleConfigurer() {
        Cours selected = tvCours.getSelectionModel().getSelectedItem();
        if (selected == null) return;
        navigateToConfigSeance(selected);
    }

    private void navigateToConfigSeance(Cours cours) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/fxml/VueConfigurationSeance.fxml"));
            Parent root = loader.load();

            VueConfigurationSeanceController controller = loader.getController();
            controller.setContext(professeur, cours);

            Stage stage = (Stage) tvCours.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("BioPresence IHEC");
            stage.setMaximized(true);

        } catch (IOException ex) {
            ex.printStackTrace();
        }
    }

    @FXML
    private void handleDeconnexion() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/fxml/LoginView.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) tvCours.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("BioPresence IHEC");
            stage.setMaximized(false);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
