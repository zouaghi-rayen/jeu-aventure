package fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait;

import fr.insarouen.iti.patronsConception.visiteur.Visitable;

public class Parametre  implements Visitable{

    private Constante constante;
    private AppelDeFonction adf;
    private Identifiant id;
    private String type;

    public Parametre(Constante constante){
        this.constante = constante;
        this.type = "constante";
    }

    public Parametre(AppelDeFonction adf){
        this.adf = adf;
        this.type = "appeldefonction";
    }

    public Parametre(Identifiant id){
        this.id = id;
        this.type = "identifiant";
    }

    public String getNom() {
        return switch (type) {
            case "constante" -> this.constante.getConstante();
            case "identifiant" -> this.id.getNom();
            case "appeldefonction" -> this.adf.getFonction();
            default -> null;
        };
    }

    public String getType(){
        return this.type;
    }
    public Constante getConstante(){return this.constante;}
    public Identifiant getIdentifiant(){return this.id;}
    public AppelDeFonction getAppelDeFonction(){return this.adf;}
    // IL FAUT RAJOUTER LES GETTEUR BANDE DE C**S



}