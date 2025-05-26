package fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait;

import fr.insarouen.iti.patronsConception.visiteur.Visiteur;
import fr.insarouen.iti.patronsConception.visiteur.Visitable;
import java.lang.Throwable;

public class Parametre  implements Visitable{

    private Constante parametre;
    private AppelDeFonction adf;
    private Identifiant id;
    private String type;

    public Parametre(Constante parametre){
        this.parametre = parametre;
        this.type = "parametre";
    }

    public Parametre(AppelDeFonction adf){
        this.adf = adf;
        this.type = "appeldefonction";
    }

    public Parametre(Identifiant id){
        this.id = id;
        this.type = "identifiant";
    }

    public String getNom(){
        return this.parametre.getConstante();
    }

    public String getType(){
        return this.type;
    }
    // IL FAUT RAJOUTER LES GETTEUR BANDE DE C**S



}