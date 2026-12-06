package fr.camara.gestiontaches.vue;

import fr.camara.gestiontaches.modele.GestionnaireTaches;
import fr.camara.gestiontaches.modele.Observateur;
import javafx.scene.control.Alert;
import javafx.scene.control.Alert.AlertType;

/**
 * Observateur qui enregistre les tâches dans un fichier à chaque changement.
 *
 * @author CAMARA Aminata Sita
 */
public class SauvegardeAutomatique implements Observateur
{
    /** Nom du fichier de sauvegarde. */
    private String nomFichier;

    /**
     * Crée une sauvegarde automatique.
     *
     * @param nomFichier le nom du fichier de sauvegarde
     */
    public SauvegardeAutomatique(String nomFichier)
    {
        this.nomFichier = nomFichier;
    }

    /**
     * Enregistre les tâches. Si l'enregistrement échoue, une erreur est affichée.
     */
    @Override
    public void miseAJour()
    {
        if (!GestionnaireTaches.getInstance().sauvegarder(nomFichier))
        {
            Alert alert = new Alert(AlertType.ERROR);
            alert.setTitle("Erreur de sauvegarde");
            alert.setHeaderText("Les tâches n'ont pas été enregistrées");
            alert.setContentText("Impossible d'écrire dans le fichier " + nomFichier + ".");
            alert.showAndWait();
        }
    }
}
