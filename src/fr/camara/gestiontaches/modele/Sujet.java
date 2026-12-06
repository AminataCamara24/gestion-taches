package fr.camara.gestiontaches.modele;

/**
 * Représente un objet observé, qui prévient ses observateurs quand il change (pattern Observer).
 *
 * @author CAMARA Aminata Sita
 */
public interface Sujet
{
    /**
     * Ajoute un observateur à prévenir.
     *
     * @param observateur l'observateur à ajouter
     */
    void ajouterObservateur(Observateur observateur);

    /**
     * Retire un observateur, qui ne sera plus prévenu.
     *
     * @param observateur l'observateur à retirer
     */
    void retirerObservateur(Observateur observateur);

    /**
     * Prévient tous les observateurs d'un changement.
     */
    void notifierObservateurs();
}
