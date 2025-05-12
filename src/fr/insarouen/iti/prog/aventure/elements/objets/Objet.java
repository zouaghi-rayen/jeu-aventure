/**
 * Classe abstraite representant un objet dans le monde du jeu.
 */

package fr.insarouen.iti.prog.aventure.elements.objets ;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.*;



/**
 * Classe abstraite representant un objet qui herite d'Entite.
 */

public abstract class Objet extends Entite{


    //Constructeur
    /**
     * Constructeur de la classe Objet.
     * 
     * @param nom Le nom de l'objet.
     * @param monde Le monde auquel appartient l'objet.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException nom déjà pris 
     */

    public Objet (String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, monde);
    }

    //Methodes

    /**
     * Methode abstraite definissant si l'objet est deplacable ou non.
     * @return true si l'objet est deplacable, false sinon.
     */

    public abstract boolean estDeplacable ();

    /**
     * Retourne une representation textuelle de l'objet(Redéfinition de la méthode toString de la super classe Object).
     * @return Une chaine de caracteres representant l'objet.
     */

    public String toString(){
        return String.format("Nom : %s %s deplacable " ,super.getNom(), this.estDeplacable()? "est":"n'est pas");

    }

}