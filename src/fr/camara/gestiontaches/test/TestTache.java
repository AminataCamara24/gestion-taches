package fr.camara.gestiontaches.test;

import fr.camara.gestiontaches.modele.Tache;
import java.time.LocalDate;

/**
 * Teste la classe Tache dans la console.
 *
 * @author CAMARA Aminata Sita
 */
public class TestTache
{
    /**
     * Crée une tâche, l'affiche, la modifie puis l'affiche de nouveau.
     *
     * @param args les arguments de la ligne de commande (non utilisés)
     */
    public static void main(String[] args)
    {
        Tache tache = new Tache("travail", "Projet Java", "Finir la classe Tache", LocalDate.now(), "haute");

        System.out.println(tache);
        System.out.println("Créée le : " + tache.getDateCreation());
        System.out.println("Pour aujourd'hui (attendu true) : " + tache.estPourAujourdhui());

        tache.setNom("Projet R3.04");
        tache.setImportance("moyenne");
        System.out.println("Après modification : " + tache);
    }
}
