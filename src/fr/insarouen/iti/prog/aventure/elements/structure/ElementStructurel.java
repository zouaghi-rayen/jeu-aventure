/**
 * Cette classe représente un élément structurel dans le monde de ce jeu.
 */

package fr.insarouen.iti.prog.aventure.elements.structure ;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.*;

/** 
 * Classe abstraite représentant un élément structurel dans le monde de ce jeu 
 */

public abstract class ElementStructurel extends Entite {

    //Constructeur
    
    /** 
     * Constructeur de la classe ElementStructurel
     * @param nom Le nom de l'élément structurel.
     * @param monde Le monde dans lequel se trouve l'élément structurel.
     */

    public ElementStructurel (String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException{
        super(nom, monde);
    }

}

