package viewcontrollers;

import Controllers.IRapportController;
import Controllers.MockRapportController;
import Models.RapportSeance;
import Models.Seance;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.print.PrinterJob;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.chart.PieChart;
import javafx.scene.control.Alert;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.text.DecimalFormat;

public class VueRapportController {

    @FXML private TextArea txtRapport;
    @FXML private PieChart piePresence;
    @FXML private Label lblResume;

    private final IRapportController rapportController = new MockRapportController();

    private Seance seance;
    private String professeurNom = "Professeur";

    @FXML
    public void initialize() {
        piePresence.setTitle("Présents vs Absents");
        if (txtRapport != null) {
            txtRapport.setStyle("-fx-font-family: 'Consolas'; -fx-font-size: 13px;");
        }
    }

    public void setContext(Seance seance, String professeurNom) {
        this.seance = seance;
        if (professeurNom != null && !professeurNom.isBlank()) this.professeurNom = professeurNom;
        refresh();
    }

    private void refresh() {
        RapportSeance r = rapportController.genererRapport(seance, professeurNom);

        // Aperçu plus joli : on garde TextArea mais on structure bien
        txtRapport.setText(buildPrettyReport(r));

        piePresence.setData(FXCollections.observableArrayList(
                new PieChart.Data("Présents", r.getPresents()),
                new PieChart.Data("Absents", r.getAbsents())
        ));

        lblResume.setText("Présence : " + r.getTauxPresencePourcent() + "%");
    }

    private String buildPrettyReport(RapportSeance r) {
        if (r == null) return "Aucun rapport.";

        DecimalFormat pct = new DecimalFormat("0");

        String line = "══════════════════════════════════════════════════════";
        String sep =  "──────────────────────────────────────────────────────";

        return ""
                + line + "\n"
                + "                 RAPPORT DE PRÉSENCE\n"
                + line + "\n"
                + "Date : " + r.getDate().toLocalDate() + "\n"
                + "Professeur : " + r.getProfesseurNom() + "\n"
                + "Matière : " + r.getMatiere() + "\n"
                + "Groupe : " + r.getNiveau() + " - " + r.getGroupe() + "\n"
                + "Durée : " + r.getDureeFormatee() + "\n\n"
                + "STATISTIQUES\n"
                + sep + "\n"
                + "Total inscrits : " + r.getTotalInscrits() + "\n"
                + "Présents : " + r.getPresents() + " (" + pct.format(r.getTauxPresencePourcent()) + "%)\n"
                + "Absents  : " + r.getAbsents() + " (" + pct.format(r.getTauxAbsencePourcent()) + "%)\n";
    }

    @FXML
    private void handleRetour() {
        if (seance == null) return;

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/fxml/VueVerificationPresence.fxml"));
            Parent root = loader.load();

            VueVerificationPresenceController vc = loader.getController();
            vc.setSeance(seance);

            Stage stage = (Stage) txtRapport.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Vérification des présences");
            stage.setMaximized(true);

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de revenir à la vérification.");
        }
    }

    @FXML
    private void handleDeconnexion() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/fxml/LoginView.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) txtRapport.getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle("Gestion de Présence - Connexion");
            stage.setMaximized(false);

        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible de retourner à la page de connexion.");
        }
    }

    @FXML
    private void handleImprimer() {
        if (txtRapport == null) return;

        PrinterJob job = PrinterJob.createPrinterJob();
        if (job == null) {
            showAlert("Impression", "Aucune imprimante disponible.");
            return;
        }

        Stage owner = (Stage) txtRapport.getScene().getWindow();
        boolean proceed = job.showPrintDialog(owner);
        if (!proceed) return;

        boolean success = job.printPage(txtRapport);
        if (success) job.endJob();
    }

    // Pitch-friendly: “Export PDF” = enregistrer un .pdf (texte) pour montrer la fonctionnalité,
    // sans dépendance externe. (Ce ne sera pas un vrai PDF binaire.)
    @FXML
    private void handleExportPdf() {
        exportAsTextWithExtension("PDF (démo texte)", "*.pdf", ".pdf");
    }

    // Pitch-friendly: “Export Excel” = CSV (Excel l’ouvre)
    @FXML
    private void handleExportExcel() {
        exportAsTextWithExtension("CSV (Excel)", "*.csv", ".csv");
    }

    private void exportAsTextWithExtension(String filterName, String filterPattern, String defaultExt) {
        if (txtRapport == null) return;

        FileChooser fc = new FileChooser();
        fc.setTitle("Enregistrer le rapport");
        fc.getExtensionFilters().add(new FileChooser.ExtensionFilter(filterName, filterPattern));

        File file = fc.showSaveDialog((Stage) txtRapport.getScene().getWindow());
        if (file == null) return;

        // assurer extension
        String path = file.getAbsolutePath();
        if (!path.toLowerCase().endsWith(defaultExt)) {
            file = new File(path + defaultExt);
        }

        try (FileWriter fw = new FileWriter(file, StandardCharsets.UTF_8)) {
            fw.write(txtRapport.getText());
            showAlert("Export", "Fichier enregistré : " + file.getName());
        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Erreur", "Impossible d'enregistrer le fichier.");
        }
    }

    private void showAlert(String title, String msg) {
        Alert a = new Alert(Alert.AlertType.INFORMATION);
        a.setTitle(title);
        a.setHeaderText(null);
        a.setContentText(msg);
        a.showAndWait();
    }
}
