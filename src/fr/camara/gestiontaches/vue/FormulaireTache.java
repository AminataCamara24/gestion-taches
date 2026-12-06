package fr.camara.gestiontaches.vue;

import fr.camara.gestiontaches.modele.GestionnaireTaches;
import fr.camara.gestiontaches.modele.Tache;
import javafx.event.ActionEvent;
import javafx.event.EventHandler;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.GridPane;
import javafx.stage.Stage;
import java.time.LocalDate;

/**
 * Fenêtre contenant le formulaire pour ajouter une tâche.
 *
 * @author CAMARA Aminata Sita
 */
public class FormulaireTache
{
    /** Fenêtre du formulaire. */
    private Stage fenetre;
    /** Champ pour le nom de la tâche. */
    private TextField champNom;
    /** Liste déroulante pour le type de la tâche. */
    private ComboBox<String> choixType;
    /** Champ pour la description de la tâche. */
    private TextField champDescription;
    /** Calendrier pour choisir la date limite. */
    private DatePicker choixDateLimite;
    /** Liste déroulante pour l'importance de la tâche. */
    private ComboBox<String> choixImportance;

    /**
     * Construit le formulaire avec des valeurs par défaut.
     */
    public FormulaireTache()
    {
        champNom = new TextField();
        champDescription = new TextField();

        choixType = new ComboBox<String>();
        choixType.getItems().addAll("travail", "loisir", "maison", "autre");
        choixType.setValue("travail");

        choixDateLimite = new DatePicker();
        choixDateLimite.setValue(LocalDate.now());

        choixImportance = new ComboBox<String>();
        choixImportance.getItems().addAll("faible", "moyenne", "haute");
        choixImportance.setValue("moyenne");

        Button boutonValider = new Button("Valider");
        boutonValider.setOnAction(new EventHandler<ActionEvent>()
        {
            @Override
            public void handle(ActionEvent event)
            {
                valider();
            }
        });

        Button boutonAnnuler = new Button("Annuler");
        boutonAnnuler.setOnAction(new EventHandler<ActionEvent>()
        {
            @Override
            public void handle(ActionEvent event)
            {
                fenetre.close();
            }
        });

        GridPane grille = new GridPane();
        grille.add(new Label("Nom"), 0, 0);
        grille.add(champNom, 1, 0);
        grille.add(new Label("Type"), 0, 1);
        grille.add(choixType, 1, 1);
        grille.add(new Label("Description"), 0, 2);
        grille.add(champDescription, 1, 2);
        grille.add(new Label("Date limite"), 0, 3);
        grille.add(choixDateLimite, 1, 3);
        grille.add(new Label("Importance"), 0, 4);
        grille.add(choixImportance, 1, 4);
        grille.add(boutonValider, 0, 5);
        grille.add(boutonAnnuler, 1, 5);

        fenetre = new Stage();
        fenetre.setTitle("Ajouter une tâche");
        fenetre.setScene(new Scene(grille, 350, 250));
    }

    /**
     * Affiche la fenêtre du formulaire.
     */
    public void afficher()
    {
        fenetre.show();
    }

    /**
     * Vérifie la saisie, ajoute la tâche au gestionnaire et ferme le formulaire.
     * Si le nom ou la date limite manque, un avertissement est affiché.
     */
    private void valider()
    {
        String nom = champNom.getText().trim();
        LocalDate dateLimite = choixDateLimite.getValue();

        if (nom.equals("") || dateLimite == null)
        {
            Alert alert = new Alert(AlertType.WARNING);
            alert.setTitle("Saisie incomplète");
            alert.setHeaderText("Il manque une information");
            alert.setContentText("Le nom et la date limite sont obligatoires.");
            alert.showAndWait();
        }
        else
        {
            Tache tache = new Tache(choixType.getValue(), nom, champDescription.getText(), dateLimite, choixImportance.getValue());
            GestionnaireTaches.getInstance().ajouter(tache);
            fenetre.close();
        }
    }
}
