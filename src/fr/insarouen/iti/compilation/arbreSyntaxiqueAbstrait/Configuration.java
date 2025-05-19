package fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait;

import fr.insarouen.iti.patronsConception.visiteur.Visitable;
import fr.insarouen.iti.patronsConception.visiteur.Visiteur;
import java.lang.Throwable;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 
 * Classe abstraite super classe de toutes les actions possibles 
 * de la calculatrice.
 * Elle implémente Visitable pour pouvoir être visitée par un visiteur.
 * @author pijama
 */

public class Configuration implements Visitable{
    private List<Affectation> affectations;

    public Configuration(ArrayList<Affectation> affectations){
        this.affectations.addAll(affectations);
    }

    public List<Affectation> getAffectations(){
        return Collections.unmodifiableList(affectations);
    }
    /**
     * Permet d'accepter un visiteur à vister la racine de l'AST.
     * @param v le visteur
     * @throws Throwable
     */
    @Override
    public void accepter(Visiteur v) throws Throwable{
        v.visiter(this);
    }
}
