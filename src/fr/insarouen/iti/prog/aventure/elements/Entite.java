/**
 * Classe abstraite representant une entité dans le monde du jeu.
 */

package fr.insarouen.iti.prog.aventure.elements;
//imports
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.*;
import java.io.Serializable;

/**
 * Classe abstraite définissant une entité avec un nom et un monde associé.
 */

public abstract class Entite implements Serializable{
    /**le nom de l'entité */
    private String nom;
    /**le monde dans lequel elle se trouve */
    private Monde monde;

    //Constructeur
    /**
     * Constructeur de la classe Entite.
     * Avant d'ajouter l'entité à un monde, 
     * vérifie qu'elle ne soit pas déjà dna sun autre monde
     * 
     * @param nom Le nom de l'entité.
     * @param monde Le monde auquel appartient l'entité.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException si le nom est déjà pris
     */

    public Entite (String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        this.nom = nom;
        this.monde = monde;
        try {
            monde.ajouter(this);
        }
        catch (EntiteDejaDansUnAutreMondeException ex){
            throw new Error ("Ne devrait pas y arriver",ex);
        }
    }


    //Méthodes 
    
    /**
     * Retourne le nom de l'entité.
     * 
     * @return Le nom de l'entité.
     */

    public String getNom(){
        return this.nom;
    }

    /**
     * Retourne le monde auquel appartient l'entité.
     * 
     * @return Le monde de l'entité.
     */

    public Monde getMonde(){
        return this.monde;
    }


    /**
     * Vérifie si l'objet passé en paramètre est égal à cette entité (Redéfinition de la méthode equals).
     * Deux entités sont égales si elles ont le même nom et appartiennent au même monde.
     * 
     * @param o L'objet à comparer.
     * @return true si les entités sont égales, false sinon.
     */

    public boolean equals(Object o){
        if (o==null || this.getClass() != o.getClass()){
            return false;
        }
        Entite e = (Entite)o;
        return this.getNom().equals(e.getNom()) && this.getMonde().equals(e.getMonde());
        
    }

    /**
     * Retourne le code de hachage de l'entité (Redéfinition de la méthode hashCode).
     * 
     * @return Un entier représentant le code de hachage.
     */

    public int hashCode() {
        return 13 * this.getNom().hashCode() + 17 * this.getMonde().hashCode();
    }


    /**
     * Retourne une représentation sous forme de chaîne de caractères de l'entité (Redéfinition de la méthode toString).
     * 
     * @return Une chaîne de caractères représentant l'entité.
     */

    public String toString(){
        return String.format("Monde : %s \nNom : %s",this.getMonde(),this.getNom());
    }

}
