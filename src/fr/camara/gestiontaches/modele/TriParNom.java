package fr.camara.gestiontaches.modele;

import java.util.Comparator;

/**
 * Stratégie de tri qui range les tâches par ordre alphabétique de nom (pattern Strategy).
 *
 * @author CAMARA Aminata Sita
 */
public class TriParNom implements Comparator<Tache>
{
    /**
     * Compare deux tâches selon leur nom, sans tenir compte des majuscules.
     *
     * @param t1 la première tâche
     * @param t2 la deuxième tâche
     * @return un nombre négatif si t1 vient avant t2, positif si après, 0 si même nom
     */
    @Override
    public int compare(Tache t1, Tache t2)
    {
        return t1.getNom().compareToIgnoreCase(t2.getNom());
    }
}
