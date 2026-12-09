package fr.camara.gestiontaches.modele;

import java.util.Comparator;

/**
 * Stratégie de tri qui range les tâches de la date limite la plus proche
 * à la plus lointaine (pattern Strategy).
 *
 * @author CAMARA Aminata Sita
 */
public class TriParDateLimite implements Comparator<Tache>
{
    /**
     * Compare deux tâches selon leur date limite.
     *
     * @param t1 la première tâche
     * @param t2 la deuxième tâche
     * @return un nombre négatif si t1 est à faire avant t2, positif si après, 0 si même date
     */
    @Override
    public int compare(Tache t1, Tache t2)
    {
        if (t1.getDateLimite().isBefore(t2.getDateLimite()))
        {
            return -1;
        }
        else if (t2.getDateLimite().isBefore(t1.getDateLimite()))
        {
            return 1;
        }
        else
        {
            return 0;
        }
    }
}
