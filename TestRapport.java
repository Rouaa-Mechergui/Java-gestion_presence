package application;

import Models.*;
import viewcontrollers.VueRapportController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.time.LocalDateTime;
import java.util.UUID;

public class TestRapport extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/fxml/VueRapport.fxml"));
        Parent root = loader.load();

        VueRapportController vc = loader.getController();

        Groupe g = new Groupe("G1", "Informatique Groupe A", "L2", 45);
        Cours c = new Cours("C1", "Programmation Java", g, "08:30 - 10:00", "B12", 45);
        Seance seance = new Seance(UUID.randomUUID().toString(), c, LocalDateTime.now(), 90, EtatSeance.EN_COURS);

        // Fake : 2 présents
        Etudiant e1 = new Etudiant("E1", "Dupont", "Jean", "FP001");
        Presence p1 = new Presence(e1);
        p1.enregistrerEntree(LocalDateTime.now().minusMinutes(80));
        p1.enregistrerSortie(LocalDateTime.now().minusMinutes(5));
        seance.getPresencesParEtudiantId().put(e1.getId(), p1);

        Etudiant e2 = new Etudiant("E2", "Martin", "Sophie", "FP002");
        Presence p2 = new Presence(e2);
        p2.enregistrerEntree(LocalDateTime.now().minusMinutes(78));
        p2.enregistrerSortie(LocalDateTime.now().minusMinutes(6));
        seance.getPresencesParEtudiantId().put(e2.getId(), p2);

        vc.setContext(seance, "Dr. Ahmed Moussa");

        stage.setTitle("Test - Rapport");
        stage.setScene(new Scene(root));
        stage.setWidth(1000);
        stage.setHeight(700);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

