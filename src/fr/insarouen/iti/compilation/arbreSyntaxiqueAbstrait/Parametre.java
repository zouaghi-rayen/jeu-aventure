package fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait;

import fr.insarouen.iti.patronsConception.visiteur.Visiteur;
import fr.insarouen.iti.patronsConception.visiteur.Visitable;
import java.lang.Throwable;

public class Parametre extends AppelDeFonction implements Visitable{

    private String parametre;

    public Parametre(String parametre){
        this.parametre = parametre;
    }

    
    public String getParametre(){
        return this.parametre;
    }

    @Override
    public void accepter(Visiteur v) throws Throwable{
        v.visiter(this);
    }

}