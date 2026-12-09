package fr.camara.gestiontaches.modele;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

/**
 * Gère la liste des tâches à effectuer.
 * Cette classe suit le pattern Singleton : il n'existe qu'un seul gestionnaire
 * dans l'application, obtenu avec la méthode getInstance.
 * C'est aussi le sujet du pattern Observer : il prévient ses observateurs
 * quand une tâche est ajoutée, modifiée ou supprimée.
 *
 * @author CAMARA Aminata Sita
 */
public class GestionnaireTaches implements Sujet
{
    /** Unique instance du gestionnaire (pattern Singleton). */
    private static GestionnaireTaches instance;
    /** Liste de toutes les tâches. */
    private ArrayList<Tache> taches;
    /** Liste des observateurs à prévenir à chaque changement. */
    private ArrayList<Observateur> observateurs;

    /**
     * Crée un gestionnaire avec une liste de tâches vide.
     * Le constructeur est privé pour empêcher la création d'un autre gestionnaire.
     */
    private GestionnaireTaches()
    {
        taches = new ArrayList<Tache>();
        observateurs = new ArrayList<Observateur>();
    }

    /**
     * Retourne l'unique gestionnaire de tâches. Il est créé au premier appel.
     *
     * @return l'unique instance de GestionnaireTaches
     */
    public static GestionnaireTaches getInstance()
    {
        if (instance == null)
        {
            instance = new GestionnaireTaches();
        }
        return instance;
    }

    /**
     * Retourne la liste de toutes les tâches.
     *
     * @return la liste des tâches
     */
    public ArrayList<Tache> getTaches()
    {
        return taches;
    }

    /**
     * Ajoute une tâche à la fin de la liste.
     *
     * @param tache la tâche à ajouter
     */
    public void ajouter(Tache tache)
    {
        taches.add(tache);
        notifierObservateurs();
    }

    /**
     * Supprime une tâche de la liste.
     *
     * @param tache la tâche à supprimer
     */
    public void supprimer(Tache tache)
    {
        taches.remove(tache);
        notifierObservateurs();
    }

    /**
     * Modifie les informations d'une tâche. La date de création ne change pas.
     *
     * @param tache       la tâche à modifier
     * @param type        le nouveau type
     * @param nom         le nouveau nom
     * @param description la nouvelle description
     * @param dateLimite  la nouvelle date limite
     * @param importance  la nouvelle importance
     */
    public void modifier(Tache tache, String type, String nom, String description, LocalDate dateLimite, String importance)
    {
        tache.setType(type);
        tache.setNom(nom);
        tache.setDescription(description);
        tache.setDateLimite(dateLimite);
        tache.setImportance(importance);
        notifierObservateurs();
    }

    /**
     * Retourne les tâches à effectuer aujourd'hui.
     *
     * @return la liste des tâches dont la date limite est la date du jour
     */
    public ArrayList<Tache> getTachesDuJour()
    {
        ArrayList<Tache> tachesDuJour = new ArrayList<Tache>();
        for (Tache tache : taches)
        {
            if (tache.estPourAujourdhui())
            {
                tachesDuJour.add(tache);
            }
        }
        return tachesDuJour;
    }

    /**
     * Trie les tâches selon la stratégie de tri donnée (pattern Strategy),
     * puis prévient les observateurs pour que le tableau s'affiche dans le nouvel ordre.
     *
     * @param strategie le comparateur qui décide de l'ordre des tâches
     */
    public void trier(Comparator<Tache> strategie)
    {
        Collections.sort(taches, strategie);
        notifierObservateurs();
    }

    /**
     * Ajoute un observateur à prévenir.
     *
     * @param observateur l'observateur à ajouter
     */
    @Override
    public void ajouterObservateur(Observateur observateur)
    {
        observateurs.add(observateur);
    }

    /**
     * Retire un observateur, qui ne sera plus prévenu.
     *
     * @param observateur l'observateur à retirer
     */
    @Override
    public void retirerObservateur(Observateur observateur)
    {
        observateurs.remove(observateur);
    }

    /**
     * Prévient tous les observateurs d'un changement.
     */
    @Override
    public void notifierObservateurs()
    {
        for (Observateur observateur : observateurs)
        {
            observateur.miseAJour();
        }
    }

    /**
     * Sauvegarde la liste des tâches dans un fichier par sérialisation.
     *
     * @param nomFichier le nom du fichier à écrire
     * @return true si la sauvegarde a réussi, false sinon
     */
    public boolean sauvegarder(String nomFichier)
    {
        try
        {
            ObjectOutputStream fichier = new ObjectOutputStream(new FileOutputStream(nomFichier));
            fichier.writeObject(taches);
            fichier.close();
            return true;
        }
        catch (IOException e)
        {
            System.out.println("Erreur de sauvegarde : " + e.getMessage());
            return false;
        }
    }

    /**
     * Charge la liste des tâches depuis un fichier, puis prévient les observateurs.
     * Si le fichier n'existe pas encore (premier lancement), la liste ne change pas.
     *
     * @param nomFichier le nom du fichier à lire
     * @return false si le fichier existe mais n'a pas pu être lu, true sinon
     */
    public boolean charger(String nomFichier)
    {
        File f = new File(nomFichier);
        if (!f.exists())
        {
            return true;
        }
        try
        {
            ObjectInputStream fichier = new ObjectInputStream(new FileInputStream(f));
            taches = (ArrayList<Tache>) fichier.readObject();
            fichier.close();
            notifierObservateurs();
            return true;
        }
        catch (IOException | ClassNotFoundException e)
        {
            System.out.println("Erreur de chargement : " + e.getMessage());
            return false;
        }
    }
}
