package fr.camara.gestiontaches.modele;

import java.util.ArrayList;

/**
 * Gère la liste des tâches à effectuer.
 *
 * @author CAMARA Aminata Sita
 */
public class GestionnaireTaches
{
    /** Liste de toutes les tâches. */
    private ArrayList<Tache> taches;

    /**
     * Crée un gestionnaire avec une liste de tâches vide.
     */
    public GestionnaireTaches()
    {
        taches = new ArrayList<Tache>();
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
    }

    /**
     * Supprime une tâche de la liste.
     *
     * @param tache la tâche à supprimer
     */
    public void supprimer(Tache tache)
    {
        taches.remove(tache);
    }
}
