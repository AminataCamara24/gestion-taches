package fr.camara.gestiontaches.modele;

/**
 * Représente un objet qui veut être prévenu quand un sujet change (pattern Observer).
 *
 * @author CAMARA Aminata Sita
 */
public interface Observateur
{
    /**
     * Méthode appelée par le sujet à chaque changement.
     */
    void miseAJour();
}
