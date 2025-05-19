package fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait;

//imports
import fr.insarouen.iti.patronsConception.visiteur.Visitable;
import fr.insarouen.iti.patronsConception.visiteur.Visiteur;
import java.lang.Throwable;


public class Identifiant implements Visitable{

    private String identifiant;

    public Identifiant(String identifiant){
        this.identifiant = identifiant;
    }

    public String getIdentifiant(){
        return this.identifiant;
    }


}