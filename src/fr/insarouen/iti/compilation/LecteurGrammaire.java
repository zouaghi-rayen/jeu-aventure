package fr.insarouen.iti.compilation;

import fr.insarouen.iti.patronsConception.visiteur.Visiteur;
import fr.insarouen.iti.patronsConception.visiteur.Visitable;
import fr.insarouen.iti.prog.aventure.data.Lecteur;
import fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait.Identifiant;
import fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait.AppelDeFonction;
import fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait.Parametre;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait.Affectation;
import fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait.Configuration;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPiece;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantPossedeObjets;
import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import java.util.List;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Collection;
import java.util.Collections;

public class LecteurGrammaire implements Visiteur,Lecteur {

    private Monde monde;
    private Collection<ConditionDeFin> conditions;
    private List<Affectation> affectations;

    public LecteurGrammaire(){
        affectations = new LinkedList<>();
        conditions = new ArrayList<>();
    }

    @Override
    public Monde getMonde(){
        return this.monde;
    }

    @Override
    public Collection<ConditionDeFin> getConditionsDeFin(){
        return Collections.unmodifiableCollection(this.conditions);
    }

    public void visiter(Configuration config) throws Throwable{
        this.affectations.addAll(config.getAffectations());
        for (Affectation affectation : this.affectations){
            Identifiant id = affectation.getIdentifiant();
            AppelDeFonction appelDeFonction = affectation.getAppelDeFonction();
            String fonction = appelDeFonction.getFonction();
            List<Parametre> parametres = appelDeFonction.getParametres();
            switch(fonction){
                case "monde":
                    this.monde = new Monde(parametres.get(0).getNom());

                case "porte":
                    Piece pieceA = new Piece(parametres.get(2).getNom(),this.monde);
                    Piece pieceB = new Piece(parametres.get(3).getNom(),this.monde);
                    if (parametres.size()==4){
                        new Porte(parametres.get(0).getNom(),this.monde,pieceA,pieceB);
                    }
                    if (parametres.size()==5){
                        Serrure serrure = new Serrure(this.monde);
                        new Porte(parametres.get(0).getNom(),this.monde, serrure,pieceA,pieceB);
                    }
                    
                case "piece":
                    new Piece(parametres.get(0).getNom(), this.monde);

                /*case "cle":
                    new Cle(parametres.get(0).getNom(), this.monde);*/
                case "humain":
                    int PV = Integer.parseInt(parametres.get(2).getNom());
                    int PF = Integer.parseInt(parametres.get(3).getNom());
                    if (this.monde.getEntite(parametres.get(4).getNom())==null){
                        throw new AssertionError();
                    }
                    Piece piece = (Piece)this.monde.getEntite(parametres.get(4).getNom());
                    new JoueurHumain(parametres.get(0).getNom(), this.monde, PV, PF, piece);
                
                case "pied_de_biche":
                    new PiedDeBiche(parametres.get(0).getNom(), this.monde);

                case "serrure":
                    new Serrure(parametres.get(0).getNom(), this.monde);

                case "monstre":
                    int PV_monstre = Integer.parseInt(parametres.get(2).getNom());
                    int PF_monstre = Integer.parseInt(parametres.get(3).getNom());
                    if (this.monde.getEntite(parametres.get(4).getNom())==null){
                        throw new AssertionError("la pièce n'existe pas");
                    }
                    Piece piece_monstre = (Piece)this.monde.getEntite(parametres.get(4).getNom());
                    new Monstre(parametres.get(0).getNom(), this.monde, PV_monstre, PF_monstre, piece_monstre);
                
                case "cdf_vivant_dans_piece":
                    if (this.monde.getEntite(parametres.get(1).getNom())==null){
                        throw new AssertionError("le joueur n'existe pas");
                    }
                    JoueurHumain joueur = (JoueurHumain)this.monde.getEntite(parametres.get(1).getNom());

                    if (this.monde.getEntite(parametres.get(2).getNom())==null){
                        throw new AssertionError("la piece n'existe pas");
                    }
                    Piece piece_fin = (Piece)this.monde.getEntite(parametres.get(2).getNom());

                    this.conditions.add(new ConditionDeFinVivantDansPiece(etatStringToEtatDuJeu(parametres.get(0).getNom()), joueur, piece_fin));
                case "cdf_vivant_possede":
                    if (this.monde.getEntite(parametres.get(1).getNom())==null){
                        throw new AssertionError("le joueur n'existe pas");
                    }
                    JoueurHumain joueur_possede = (JoueurHumain)this.monde.getEntite(parametres.get(1).getNom());

                    if (this.monde.getEntite(parametres.get(2).getNom())==null){
                        throw new AssertionError("l'objet n'existe pas");
                    }
                    Objet objet_fin = (Objet)this.monde.getEntite(parametres.get(2).getNom());
                    this.conditions.add(new ConditionDeFinVivantPossedeObjets(etatStringToEtatDuJeu(parametres.get(0).getNom()), joueur_possede, objet_fin));
            }
        }
    }   
private EtatDuJeu etatStringToEtatDuJeu(String etat_str){
        EtatDuJeu etat;
        switch (etat_str){
            case "SUCCES":
                return EtatDuJeu.SUCCES;

            case "ENCOURS":
                return  EtatDuJeu.ENCOURS;

            case "ECHEC":
                return  EtatDuJeu.ECHEC;
        }  
    return null;
}  
}

