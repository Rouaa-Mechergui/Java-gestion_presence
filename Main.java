package application;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * Point d'entrée de l'application
 * Charge et affiche l'interface de connexion
 */
public class Main extends Application {
    
	@Override
	public void start(Stage primaryStage) {
	    try {
	        System.out.println("🚀 Démarrage de l'application...");
	        DemoData.init();
	        
	        FXMLLoader loader = new FXMLLoader(getClass().getResource("/views/fxml/LoginView.fxml"));
	        Parent root = loader.load();
	        
	        Scene scene = new Scene(root);
	        
	        // Titre unique de l'application
	        primaryStage.setTitle("BioPrésence IHEC");
	        primaryStage.setScene(scene);
	        primaryStage.setResizable(false);
	        primaryStage.show();
	        
	        System.out.println("✅ Application lancée avec succès!");
	        
	    } catch(Exception e) {
	        System.err.println("❌ Erreur lors du lancement:");
	        e.printStackTrace();
	    }
	}

    public static void main(String[] args) {
        launch(args);
    }

	
}