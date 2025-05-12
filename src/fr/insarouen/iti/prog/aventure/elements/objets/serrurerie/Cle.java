package fr.insarouen.iti.prog.aventure.elements.objets.serrurerie;

// les imports
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.Monde;
// les exceptions
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;

/**
 * Classe representant une clé qui pemettra d'ouvrir des serrures. Clé herite d'Objet.
 */
public class Cle extends Objet{

    //Constructeur
    /**
     * Constructeur de la classe Clé
     * @param nom Le nom de la clé
     * @param monde Le monde dans lequel est la clé
     * @throws NomDEntiteDejaUtiliseDansLeMondeException lorsqu'on essaie de créer dune clé avec un nom déjà utilisé
     */

    protected Cle(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom,monde);
    }

    //Methode 
    /**
     * indique si la clé est déplaçable ou non 
     * @return  toujours true car une clé est toujours déplacable
     */
    public boolean estDeplacable(){
        return true;
    }
}