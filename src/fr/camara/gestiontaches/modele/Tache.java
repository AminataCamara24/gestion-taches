package fr.camara.gestiontaches.modele;

import java.io.Serializable;
import java.time.LocalDate;

/**
 * Représente une tâche à effectuer.
 * Une tâche possède un type, un nom, une description, une date de création
 * (remplie automatiquement avec la date du jour), une date limite et une importance.
 *
 * @author CAMARA Aminata Sita
 */
public class Tache implements Serializable
{
    /** Type de la tâche (travail, loisir, ...). */
    private String type;
    /** Nom de la tâche. */
    private String nom;
    /** Description de la tâche. */
    private String description;
    /** Date de création, remplie automatiquement avec la date du jour. */
    private LocalDate dateCreation;
    /** Date avant laquelle la tâche doit être faite. */
    private LocalDate dateLimite;
    /** Importance de la tâche (faible, moyenne, haute). */
    private String importance;

    

    /**
     * Crée une nouvelle tâche. La date de création est la date du jour.
     *
     * @param type        le type de la tâche (travail, loisir, ...)
     * @param nom         le nom de la tâche
     * @param description la description de la tâche
     * @param dateLimite  la date avant laquelle la tâche doit être faite
     * @param importance  l'importance de la tâche (faible, moyenne, haute)
     */
    public Tache(String type, String nom, String description, LocalDate dateLimite, String importance)
    {
        this.type = type;
        this.nom = nom;
        this.description = description;
        this.dateCreation = LocalDate.now();
        this.dateLimite = dateLimite;
        this.importance = importance;
    }

    /**
     * Retourne le type de la tâche.
     *
     * @return le type de la tâche
     */
    public String getType()
    {
        return type;
    }

    /**
     * Retourne le nom de la tâche.
     *
     * @return le nom de la tâche
     */
    public String getNom()
    {
        return nom;
    }

    /**
     * Retourne la description de la tâche.
     *
     * @return la description de la tâche
     */
    public String getDescription()
    {
        return description;
    }

    /**
     * Retourne la date de création de la tâche.
     *
     * @return la date de création de la tâche
     */
    public LocalDate getDateCreation()
    {
        return dateCreation;
    }

    /**
     * Retourne la date limite de la tâche.
     *
     * @return la date limite de la tâche
     */
    public LocalDate getDateLimite()
    {
        return dateLimite;
    }

    /**
     * Retourne l'importance de la tâche.
     *
     * @return l'importance de la tâche
     */
    public String getImportance()
    {
        return importance;
    }

    /**
     * Modifie le type de la tâche.
     *
     * @param type le nouveau type de la tâche
     */
    public void setType(String type)
    {
        this.type = type;
    }

    /**
     * Modifie le nom de la tâche.
     *
     * @param nom le nouveau nom de la tâche
     */
    public void setNom(String nom)
    {
        this.nom = nom;
    }

    /**
     * Modifie la description de la tâche.
     *
     * @param description la nouvelle description de la tâche
     */
    public void setDescription(String description)
    {
        this.description = description;
    }

    /**
     * Modifie la date limite de la tâche.
     *
     * @param dateLimite la nouvelle date limite de la tâche
     */
    public void setDateLimite(LocalDate dateLimite)
    {
        this.dateLimite = dateLimite;
    }

    /**
     * Modifie l'importance de la tâche.
     *
     * @param importance la nouvelle importance de la tâche
     */
    public void setImportance(String importance)
    {
        this.importance = importance;
    }

    /**
     * Indique si la tâche est à effectuer aujourd'hui.
     *
     * @return true si la date limite est la date du jour, false sinon
     */
    public boolean estPourAujourdhui()
    {
        return dateLimite.isEqual(LocalDate.now());
    }

    /**
     * Retourne la tâche sous forme de texte.
     *
     * @return le nom, le type, l'importance et la date limite de la tâche
     */
    public String toString()
    {
        return nom + " (" + type + ", importance " + importance + ", pour le " + dateLimite + ")";
    }
}
