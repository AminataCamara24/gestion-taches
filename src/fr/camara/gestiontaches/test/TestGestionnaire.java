package fr.camara.gestiontaches.test;

import fr.camara.gestiontaches.modele.GestionnaireTaches;
import fr.camara.gestiontaches.modele.Observateur;
import fr.camara.gestiontaches.modele.Tache;
import java.time.LocalDate;

/**
 * Teste la classe GestionnaireTaches dans la console.
 * Cette classe est aussi un observateur : elle affiche la liste à chaque changement.
 *
 * @author CAMARA Aminata Sita
 */
public class TestGestionnaire implements Observateur
{
    /**
     * Affiche la liste des tâches quand le gestionnaire change.
     */
    @Override
    public void miseAJour()
    {
        System.out.println("Observateur prévenu : " + GestionnaireTaches.getInstance().getTaches());
    }

    /**
     * Ajoute, modifie et supprime des tâches pour vérifier le gestionnaire.
     *
     * @param args les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args)
    {
        GestionnaireTaches gestionnaire = GestionnaireTaches.getInstance();
        System.out.println("Même gestionnaire (attendu true) : " + (gestionnaire == GestionnaireTaches.getInstance()));

        TestGestionnaire observateur = new TestGestionnaire();
        gestionnaire.ajouterObservateur(observateur);

        Tache projet = new Tache("travail", "Projet Java", "Finir l'étape 2", LocalDate.now(), "haute");
        Tache cinema = new Tache("loisir", "Cinéma", "Choisir un film", LocalDate.now(), "faible");

        System.out.println("--- Ajout de deux tâches ---");
        gestionnaire.ajouter(projet);
        gestionnaire.ajouter(cinema);

        System.out.println("--- Modification ---");
        gestionnaire.modifier(cinema, "loisir", "Théâtre", "Choisir une pièce", LocalDate.now(), "moyenne");

        System.out.println("--- Suppression ---");
        gestionnaire.supprimer(projet);

        System.out.println("Tâches du jour : " + gestionnaire.getTachesDuJour());

        System.out.println("--- Ajout sans observateur (rien ne doit s'afficher) ---");
        gestionnaire.retirerObservateur(observateur);
        gestionnaire.ajouter(projet);
    }
}
