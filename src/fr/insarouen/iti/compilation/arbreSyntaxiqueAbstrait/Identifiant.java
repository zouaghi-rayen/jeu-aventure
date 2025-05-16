package fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait;

//imports
import fr.insarouen.iti.patronsConception.visiteur.Visitable;
import fr.insarouen.iti.patronsConception.visiteur.Visiteur;
import java.lang.Throwable;


public class Identifiant extends Affectation implements Visitable{

    private String identifiant;

    public Identifiant(String identifiant){
        this.identifiant = identifiant;
    }

    public String getIdentifiant(){
        return this.identifiant;
    }

    @Override
    public String toString(){
        String.format("Identifiant {%s}",this.getIdentifiant());
    }
    
    @Override
    public void accepter(Visiteur v) throws Throwable{
        v.visiter(this);
    }
}