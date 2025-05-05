/**
 * Classe representant un PiedDeBiche dans le jeu.
 */
package fr.insarouen.iti.prog.aventure.elements.objets ;

import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.*;


/**
 * Classe representant un PiedDeBiche, un objet pouvant etre utilise dans le jeu.
 */
public class PiedDeBiche extends Objet{

    //Constructeur
    /**
     * Constructeur de la classe PiedDeBiche.
     * 
     * @param nom   Le nom du PiedDeBiche.
     * @param monde Le monde dans lequel se trouve le PiedDeBiche.
     */
    public PiedDeBiche (String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException{
        super(nom, monde);
    }

    /**
     * Methode indiquant si l'objet est deplacable.
     * 
     * @return true, car un PiedDeBiche est toujours deplacable (Depuis le tp1 mais cela pourrait être changé dans le main).
     */
    public boolean estDeplacable(){
        return true;
    }
}
