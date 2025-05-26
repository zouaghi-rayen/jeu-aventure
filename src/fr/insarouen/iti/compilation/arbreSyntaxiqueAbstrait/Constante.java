package fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait;

import fr.insarouen.iti.patronsConception.visiteur.Visiteur;
import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.patronsConception.visiteur.Visitable;
import java.lang.Throwable;

public class Constante {

    private String constante;
    private Integer naturel;
    private EtatDuJeu etat;
    private String type;

    public Constante(String constante){
        this.constante = constante;
        this.type = "constante";
    }

    public Constante(Integer naturel){
        this.naturel = naturel;
        this.type = "naturel";
    }

    public Constante(EtatDuJeu etat){
        this.etat = etat;
        this.type = "etatdujeu";
    }

    public String getConstante() {
        return switch (this.type) {
            case "constante" -> this.constante;
            case "naturel" -> this.naturel.toString();
            case "etatdujeu" -> this.etat.toString();
            default -> null;
        };
    }


    public String getType(){
        return this.type;
    }


}