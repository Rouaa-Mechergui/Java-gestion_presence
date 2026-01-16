package application;

import Models.Cours;
import Models.Groupe;
import viewcontrollers.VueConfigurationSeanceController;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class TestConfigSeance extends Application {

    @Override
    public void start(Stage stage) throws Exception {

        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/fxml/VueConfigurationSeance.fxml"));
        Parent root = loader.load();

        // Récupérer le controller APRÈS load()
        VueConfigurationSeanceController controller = loader.getController();

        // Créer un cours de test
        Groupe g = new Groupe("G1", "Informatique Groupe A", "L2", 28);
        Cours coursTest = new Cours("C1", "Programmation Java", g, "08:30 - 10:00", "B12", 28);

        // Injecter le cours dans la vue
        controller.setCours(coursTest);

        stage.setTitle("Test - Configuration Séance");
        stage.setScene(new Scene(root));
        stage.setWidth(900);
        stage.setHeight(600);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

