package application;

import Models.Cours;
import Models.Groupe;
import Models.Seance;
import Models.EtatSeance;
import viewcontrollers.VueSeanceEnCoursController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.time.LocalDateTime;
import java.util.UUID;

public class TestSeanceEnCours extends Application {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/fxml/VueSeanceEnCours.fxml"));
        Parent root = loader.load();

        VueSeanceEnCoursController controller = loader.getController();

        Groupe g = new Groupe("G1", "Informatique Groupe A", "L2", 45);
        Cours c = new Cours("C1", "Programmation Java", g, "08:30 - 10:00", "B12", 45);

        Seance seance = new Seance(UUID.randomUUID().toString(), c, LocalDateTime.now(), 90, EtatSeance.EN_COURS);
        controller.setSeance(seance);

        stage.setTitle("Test - Séance en cours");
        stage.setScene(new Scene(root));
        stage.setWidth(1000);
        stage.setHeight(700);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

