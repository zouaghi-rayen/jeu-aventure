package fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait;

import fr.insarouen.iti.patronsConception.visiteur.Visiteur;
import fr.insarouen.iti.patronsConception.visiteur.Visitable;
import java.lang.Throwable;

public class Parametre  implements Visitable{

    private String parametre;

    public Parametre(String parametre){
        this.parametre = parametre;
    }

    
    public String getNom(){
        return this.parametre;
    }


}