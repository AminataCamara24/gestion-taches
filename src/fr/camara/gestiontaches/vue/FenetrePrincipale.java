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
import javafx.scene.control.ButtonType;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import fr.camara.gestiontaches.modele.TriParDateLimite;
import fr.camara.gestiontaches.modele.TriParNom;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Optional;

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
        boutonAjouter.setId("boutonAjouter");
        boutonModifier.setId("boutonModifier");
        boutonSupprimer.setId("boutonSupprimer");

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

        boutonSupprimer.setOnAction(new EventHandler<ActionEvent>()
        {
            @Override
            public void handle(ActionEvent event)
            {
                supprimerSelection();
            }
        });

        Button boutonTriDate = new Button("Trier par date");
        Button boutonTriNom = new Button("Trier par nom");
        boutonTriDate.getStyleClass().add("bouton-tri");
        boutonTriNom.getStyleClass().add("bouton-tri");

        boutonTriDate.setOnAction(new EventHandler<ActionEvent>()
        {
            @Override
            public void handle(ActionEvent event)
            {
                gestionnaire.trier(new TriParDateLimite());
            }
        });

        boutonTriNom.setOnAction(new EventHandler<ActionEvent>()
        {
            @Override
            public void handle(ActionEvent event)
            {
                gestionnaire.trier(new TriParNom());
            }
        });

        HBox barreBoutons = new HBox(10, boutonAjouter, boutonModifier, boutonSupprimer, boutonTriDate, boutonTriNom);
        barreBoutons.getStyleClass().add("barre-boutons");

        BorderPane racine = new BorderPane();
        racine.setCenter(tableau);
        racine.setBottom(barreBoutons);

        Scene scene = new Scene(racine, 900, 500);
        scene.getStylesheets().add("style.css");
        primaryStage.setTitle("Gestion de tâches");
        primaryStage.setScene(scene);
        primaryStage.show();

        afficherTachesDuJour();
    }

    /**
     * Affiche dans une boîte de dialogue les tâches à effectuer aujourd'hui.
     */
    private void afficherTachesDuJour()
    {
        ArrayList<Tache> tachesDuJour = gestionnaire.getTachesDuJour();
        String texte = "";
        if (tachesDuJour.isEmpty())
        {
            texte = "Aucune tâche à effectuer aujourd'hui.";
        }
        else
        {
            for (Tache tache : tachesDuJour)
            {
                texte = texte + "- " + tache.getNom() + " (importance " + tache.getImportance() + ")\n";
            }
        }
        Alert alert = new Alert(AlertType.INFORMATION);
        alert.setTitle("Tâches du jour");
        alert.setHeaderText("À faire aujourd'hui (" + LocalDate.now() + ")");
        alert.setContentText(texte);
        alert.showAndWait();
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
            afficherAucuneSelection();
        }
        else
        {
            FormulaireTache formulaire = new FormulaireTache(tache);
            formulaire.afficher();
        }
    }

    /**
     * Supprime la tâche sélectionnée dans le tableau, après confirmation.
     * Si aucune tâche n'est sélectionnée, un avertissement est affiché.
     */
    private void supprimerSelection()
    {
        Tache tache = tableau.getSelectionModel().getSelectedItem();
        if (tache == null)
        {
            afficherAucuneSelection();
        }
        else
        {
            Alert alert = new Alert(AlertType.CONFIRMATION);
            alert.setTitle("Confirmation");
            alert.setHeaderText("Voulez-vous supprimer cette tâche ?");
            alert.setContentText(tache.toString());
            Optional<ButtonType> resultat = alert.showAndWait();
            if (resultat.isPresent() && resultat.get() == ButtonType.OK)
            {
                gestionnaire.supprimer(tache);
            }
        }
    }

    /**
     * Affiche un avertissement quand aucune tâche n'est sélectionnée.
     */
    private void afficherAucuneSelection()
    {
        Alert alert = new Alert(AlertType.WARNING);
        alert.setTitle("Aucune sélection");
        alert.setHeaderText("Aucune tâche sélectionnée");
        alert.setContentText("Cliquez d'abord sur une tâche du tableau.");
        alert.showAndWait();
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
