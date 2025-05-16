package fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait;

//les imports
import fr.insarouen.iti.patronsConception.visiteur.Visitable;
import fr.insarouen.iti.patronsConception.visiteur.Visiteur;
import java.lang.Throwable;

public class Affectation extends Configuration implements Visitable{

    private AppelDeFonction appelDeFonction;
    private Identifiant id;

    public Affectation(Identifiant id, AppelDeFonction appelDeFonction){
        super()
        this.id = id;
        this.appelDeFonction = appelDeFonction;
    }

    public Identifiant getIdentifiant(){
        return this.id;
    }

    public AppelDeFonction getAppelDeFonction(){
        return this.appelDeFonction;
    }

    @Override
    public String toString(){
        return String.format("Affectation{ Identifiant = %s, AppelDeFonction = %s",this.getIdentifiant(),this.getAppelDeFonction());
    }

    @Override
    public void accepter(Visiteur v) throws Throwable{
        v.visiter(this);
    }
} 