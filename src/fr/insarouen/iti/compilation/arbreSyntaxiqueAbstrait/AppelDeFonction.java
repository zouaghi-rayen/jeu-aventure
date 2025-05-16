package fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait;

//imports
import fr.insarouen.iti.patronsConception.visiteur.Visitable;
import fr.insarouen.iti.patronsConception.visiteur.Visiteur;
import fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait.Parametre;
import java.lang.Throwable;
import java.util.Collections;
import java.util.ArrayList;
import java.util.List;

public class AppelDeFonction extends Affectation implements Visitable{

    private String fonction;
    private List<Parametre> params;

    public AppelDeFonction(String fonction, ArrayList<Parametre> params){
        this.fonction = fonction;
        this.params.addAll(params);
    }

    public String getFonction(){
        return this.fonction;
    }

    public List<Parametre> getParametres(){
        return Collections.unmodifiableList(params);
    }

    @Override
    public String toString(){
        return String.format("Appel de fonction  {Fonction : %s, Parametres : %s}",this.getFonction(),this.getParametres());
    }

    @Override
    public void accepter(Visiteur v) throws Throwable{
        v.visiter(this);
    }
}