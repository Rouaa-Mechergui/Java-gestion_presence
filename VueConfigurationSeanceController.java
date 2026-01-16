package viewcontrollers;

import Controllers.ISeanceController;
import Controllers.MockSeanceController;
import Models.Cours;
import Models.Professeur;
import Models.Seance;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.control.Spinner;
import javafx.scene.control.SpinnerValueFactory;
import javafx.stage.Stage;

import java.io.IOException;

public class VueConfigurationSeanceController {

    @FXML private Label lblMatiere;
    @FXML private Label lblGroupe;
    @FXML private Label lblNiveau;
    @FXML private Label lblNbInscrits;
    @FXML private Spinner<Integer> spDuree;
    @FXML private Label lblMessage;

    private final ISeanceController seanceController = new MockSeanceController();

    private Cours cours;
    private Professeur professeur;

    @FXML
    public void initialize() {
        // Durée entre 30 et 240 minutes, pas de 5, valeur par défaut 90
        if (spDuree != null) {
            spDuree.setValueFactory(new SpinnerValueFactory.IntegerSpinnerValueFactory(30, 240, 90, 5)); // [web:747]
        }
    }

    public void setContext(Professeur professeur, Cours cours) {
        this.professeur = professeur;
        setCours(cours);
    }

    public void setCours(Cours cours) {
        this.cours = cours;
        if (cours == null) return;

        if (lblMatiere != null) lblMatiere.setText(cours.getNomMatiere());
        if (lblGroupe != null) lblGroupe.setText(cours.getGroupe() != null ? cours.getGroupe().getNom() : "");
        if (lblNiveau != null) lblNiveau.setText(cours.getGroupe() != null ? cours.getGroupe().getNiveau() : "");
        if (lblNbInscrits != null) lblNbInscrits.setText(String.valueOf(cours.getNombreEtudiants()));

        if (spDuree != null && spDuree.getValueFactory() != null) {
            spDuree.getValueFactory().setValue(cours.getDureeMinutes());
        }
    }

    @FXML
    private void handleLancerCours() {
        if (cours == null) {
            if (lblMessage != null) lblMessage.setText("Aucun cours sélectionné.");
            return;
        }

        int duree = (spDuree != null) ? spDuree.getValue() : cours.getDureeMinutes();
        Seance seance = seanceController.demarrerSeance(cours, duree);

        if (lblMessage != null) {
            lblMessage.setText("Séance lancée : " + seance.getCours().getNomMatiere());
        }

        navigateToSeanceEnCours(seance);
    }

    @FXML
    private void handleRetour() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/fxml/DashboardView.fxml"));
            Parent root = loader.load();

            DashboardViewController dash = loader.getController();
            dash.setProfesseur(professeur);

            Stage stage = (Stage) lblMatiere.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("IHEC BioAttend");
            stage.setMaximized(true);

        } catch (IOException e) {
            e.printStackTrace();
            if (lblMessage != null) lblMessage.setText("Erreur retour Dashboard.");
        }
    }

    private void navigateToSeanceEnCours(Seance seance) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/fxml/VueSeanceEnCours.fxml"));
            Parent root = loader.load();

            VueSeanceEnCoursController controller = loader.getController();
            controller.setSeance(seance);

            Stage stage = (Stage) lblMatiere.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("IHEC BioAttend");
            stage.setMaximized(true);

        } catch (IOException e) {
            e.printStackTrace();
            if (lblMessage != null) lblMessage.setText("Erreur lors de l'ouverture de la séance.");
        }
    }
}
