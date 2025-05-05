package fr.insarouen.iti.prog.aventure.elements.objets.serrurerie;

// les imports
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.Monde;
// les exceptions
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;

public class Cle extends Objet{
    protected Cle(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException,EntiteDejaDansUnAutreMondeException{
        super(nom,monde);
    }

    public boolean estDeplacable(){
        return true;
    }
}