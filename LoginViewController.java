package viewcontrollers;

import Controllers.IAuthController;
import Controllers.MockAuthController;
import Models.Professeur;
import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.stage.Stage;

import java.io.IOException;

public class LoginViewController {

    @FXML private TextField txtLogin;
    @FXML private Label lblEmpreinte;
    @FXML private Label lblMessage;
    @FXML private Button btnScan;
    @FXML private Button btnLogin;

    private IAuthController authController;
    private String scannedFingerprint;

    @FXML
    public void initialize() {
        authController = new MockAuthController();
        resetUI();
    }

    private String normalizeLogin(String login) {
        return (login == null) ? "" : login.trim().toLowerCase();
    }

    @FXML
    private void handleScanFingerprint() {
        btnScan.setDisable(true);
        btnLogin.setDisable(true);
        btnScan.setText("⏳ Scan en cours...");
        lblEmpreinte.setText("Veuillez placer votre doigt sur le scanner...");
        lblMessage.setText("");

        // important: dire au mock quel login on veut scanner
        String login = normalizeLogin(txtLogin.getText());
        if (authController instanceof MockAuthController) {
            ((MockAuthController) authController).setCurrentLogin(login);
        }

        new Thread(() -> {
            scannedFingerprint = authController.scanFingerprint();
            Platform.runLater(() -> {
                if (scannedFingerprint != null && !scannedFingerprint.isBlank()) {
                    lblEmpreinte.setText("✅ Empreinte scannée.");
                    btnLogin.setDisable(false);
                } else {
                    lblEmpreinte.setText("❌ Erreur lors du scan");
                }
                btnScan.setDisable(false);
                btnScan.setText("👆 Scanner l'empreinte");
            });
        }).start();
    }

    @FXML
    private void handleLogin() {
        String login = normalizeLogin(txtLogin.getText());

        if (login.isEmpty()) { showError("⚠️ Veuillez entrer votre login"); return; }
        if (scannedFingerprint == null || scannedFingerprint.isBlank()) { showError("⚠️ Veuillez scanner votre empreinte"); return; }

        btnLogin.setDisable(true);
        btnScan.setDisable(true);
        txtLogin.setDisable(true);
        lblMessage.setText("⏳ Authentification en cours...");

        new Thread(() -> {
            Professeur professeur = authController.authenticate(login, scannedFingerprint);
            Platform.runLater(() -> {
                if (professeur != null) {
                    showSuccess("✅ Bienvenue " + professeur.getNomComplet() + " !");
                    navigateToDashboard(professeur);
                } else {
                    showError("❌ Login ou empreinte incorrecte");
                    btnScan.setDisable(false);
                    txtLogin.setDisable(false);
                    scannedFingerprint = null;
                    btnLogin.setDisable(true);
                }
            });
        }).start();
    }

    private void navigateToDashboard(Professeur professeur) {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/fxml/DashboardView.fxml"));
            Parent root = loader.load();

            DashboardViewController controller = loader.getController();
            controller.setProfesseur(professeur);

            Stage stage = (Stage) btnLogin.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("BioPrésence IHEC");
            stage.setMaximized(true);
        } catch (IOException e) {
            e.printStackTrace();
            showError("❌ Erreur chargement Dashboard");
        }
    }

    private void showError(String message) { lblMessage.setText(message); }
    private void showSuccess(String message) { lblMessage.setText(message); }

    private void resetUI() {
        txtLogin.clear();
        lblEmpreinte.setText("Aucune empreinte scannée");
        lblMessage.setText("");
        btnLogin.setDisable(true);
        scannedFingerprint = null;
    }
}
