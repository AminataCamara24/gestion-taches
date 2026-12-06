package fr.camara.gestiontaches.vue;

import fr.camara.gestiontaches.modele.GestionnaireTaches;
import fr.camara.gestiontaches.modele.Observateur;
import fr.camara.gestiontaches.modele.Tache;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

/**
 * Fenêtre principale de l'application de gestion de tâches.
 * C'est un observateur du gestionnaire : son tableau se met à jour à chaque changement.
 *
 * @author CAMARA Aminata Sita
 */
public class FenetrePrincipale extends Application implements Observateur
{
    /** Nom du fichier où les tâches sont enregistrées. */
    private static final String FICHIER = "taches.dat";
    /** Gestionnaire qui contient les tâches à afficher. */
    private GestionnaireTaches gestionnaire;
    /** Tableau qui affiche les tâches. */
    private TableView<Tache> tableau;
    /** Bouton pour ajouter une tâche. */
    private Button boutonAjouter;
    /** Bouton pour modifier la tâche sélectionnée. */
    private Button boutonModifier;
    /** Bouton pour supprimer la tâche sélectionnée. */
    private Button boutonSupprimer;

    /**
     * Construit et affiche la fenêtre principale.
     *
     * @param primaryStage la fenêtre créée par JavaFX
     */
    @Override
    public void start(Stage primaryStage)
    {
        gestionnaire = GestionnaireTaches.getInstance();

        tableau = new TableView<Tache>();
        ajouterColonne("Nom", "nom", 150);
        ajouterColonne("Type", "type", 100);
        ajouterColonne("Description", "description", 290);
        ajouterColonne("Créée le", "dateCreation", 110);
        ajouterColonne("Date limite", "dateLimite", 110);
        ajouterColonne("Importance", "importance", 110);

        chargerTaches();
        gestionnaire.ajouterObservateur(this);
        miseAJour();

        boutonAjouter = new Button("Ajouter");
        boutonModifier = new Button("Modifier");
        boutonSupprimer = new Button("Supprimer");

        boutonAjouter.setOnAction(new EventHandler<ActionEvent>()
        {
            @Override
            public void handle(ActionEvent event)
            {
                FormulaireTache formulaire = new FormulaireTache();
                formulaire.afficher();
            }
        });

        boutonModifier.setOnAction(new EventHandler<ActionEvent>()
        {
            @Override
            public void handle(ActionEvent event)
            {
                modifierSelection();
            }
        });

        HBox barreBoutons = new HBox(10, boutonAjouter, boutonModifier, boutonSupprimer);

        BorderPane racine = new BorderPane();
        racine.setCenter(tableau);
        racine.setBottom(barreBoutons);

        Scene scene = new Scene(racine, 900, 500);
        primaryStage.setTitle("Gestion de tâches");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    /**
     * Ajoute une colonne au tableau.
     *
     * @param titre    le titre affiché en haut de la colonne
     * @param attribut le nom de l'attribut de Tache à afficher
     * @param largeur  la largeur de la colonne en pixels
     */
    private void ajouterColonne(String titre, String attribut, int largeur)
    {
        TableColumn<Tache, Object> colonne = new TableColumn<Tache, Object>(titre);
        colonne.setCellValueFactory(new PropertyValueFactory<Tache, Object>(attribut));
        colonne.setPrefWidth(largeur);
        tableau.getColumns().add(colonne);
    }

    /**
     * Charge les tâches enregistrées et active la sauvegarde automatique.
     * Si le fichier est illisible, la sauvegarde reste désactivée pour ne pas l'écraser.
     */
    private void chargerTaches()
    {
        if (gestionnaire.charger(FICHIER))
        {
            gestionnaire.ajouterObservateur(new SauvegardeAutomatique(FICHIER));
        }
        else
        {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Erreur de chargement");
            alert.setHeaderText("Le fichier " + FICHIER + " est illisible");
            alert.setContentText("Les changements ne seront pas enregistrés.");
            alert.showAndWait();
        }
    }

    /**
     * Ouvre le formulaire rempli avec la tâche sélectionnée dans le tableau.
     * Si aucune tâche n'est sélectionnée, un avertissement est affiché.
     */
    private void modifierSelection()
    {
        Tache tache = tableau.getSelectionModel().getSelectedItem();
        if (tache == null)
        {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setTitle("Aucune sélection");
            alert.setHeaderText("Aucune tâche sélectionnée");
            alert.setContentText("Cliquez d'abord sur une tâche du tableau.");
            alert.showAndWait();
        }
        else
        {
            FormulaireTache formulaire = new FormulaireTache(tache);
            formulaire.afficher();
        }
    }

    /**
     * Met à jour le tableau avec les tâches du gestionnaire.
     */
    @Override
    public void miseAJour()
    {
        tableau.setItems(FXCollections.observableArrayList(gestionnaire.getTaches()));
        tableau.refresh();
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
