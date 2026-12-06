package fr.camara.gestiontaches.test;

import fr.camara.gestiontaches.modele.GestionnaireTaches;
import fr.camara.gestiontaches.modele.Tache;
import java.time.LocalDate;

/**
 * Teste la sauvegarde et le chargement des tâches dans la console.
 *
 * @author CAMARA Aminata Sita
 */
public class TestSauvegarde
{
    /**
     * Sauvegarde une tâche, la supprime de la liste puis la recharge depuis le fichier.
     *
     * @param args les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args)
    {
        GestionnaireTaches gestionnaire = GestionnaireTaches.getInstance();

        System.out.println("Fichier absent (attendu true) : " + gestionnaire.charger("absent.dat"));

        Tache projet = new Tache("travail", "Projet Java", "Finir l'étape 3", LocalDate.now(), "haute");
        gestionnaire.ajouter(projet);
        System.out.println("Sauvegarde (attendu true) : " + gestionnaire.sauvegarder("test.dat"));

        gestionnaire.supprimer(projet);
        System.out.println("Après suppression : " + gestionnaire.getTaches());

        System.out.println("Chargement (attendu true) : " + gestionnaire.charger("test.dat"));
        System.out.println("Après chargement : " + gestionnaire.getTaches());
    }
}
