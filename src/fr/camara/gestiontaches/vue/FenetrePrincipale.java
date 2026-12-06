package fr.camara.gestiontaches.vue;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.BorderPane;
import javafx.stage.Stage;

/**
 * Fenêtre principale de l'application de gestion de tâches.
 *
 * @author CAMARA Aminata Sita
 */
public class FenetrePrincipale extends Application
{
    /**
     * Construit et affiche la fenêtre principale.
     *
     * @param primaryStage la fenêtre créée par JavaFX
     */
    @Override
    public void start(Stage primaryStage)
    {
        BorderPane racine = new BorderPane();

        Scene scene = new Scene(racine, 900, 500);
        primaryStage.setTitle("Gestion de tâches");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Lance l'application.
     *
     * @param args les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args)
    {
        launch(args);
    }
}
