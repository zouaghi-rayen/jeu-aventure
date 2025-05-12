package fr.insarouen.iti.prog.aventure.elements.structure;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.Activable;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleAvecObjetException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * Classe représentant une porte reliant deux pièces.
 */
public class Porte extends ElementStructurel implements Activable {
    /**les pieces reliées par la porte */
    private Piece pieceA, pieceB;
    /**l'etat de la porte */
    private Etat etat;
    /**la serrure sur la porte */
    private Serrure serrure;

    /**
     * Constructeur pour une porte sans serrure
     * @param nom le nom de la porte 
     * @param monde le monde de la porte 
     * @param pieceA la pièce d'un coté de la porte
     * @param pieceB la piece de l'autre côté
     * @throws NomDEntiteDejaUtiliseDansLeMondeException si la porte a un nom déjà utilisé
     */ 
    public Porte(String nom, Monde monde, Piece pieceA, Piece pieceB) 
            throws NomDEntiteDejaUtiliseDansLeMondeException {
        super(nom, monde);
        this.pieceA = pieceA;
        this.pieceB = pieceB;
        this.etat = Etat.FERME;
        pieceA.addPorte(this);
        pieceB.addPorte(this);
    }

    /**
     * Constructeur pour une porte avec serrure
     * @param nom le nom de la porte 
     * @param monde le monde de la porte 
     * @param pieceA la pièce d'un coté de la porte
     * @param pieceB la piece de l'autre côté
     * @param serrure la seruure entre les deux
     * @throws NomDEntiteDejaUtiliseDansLeMondeException si la porte a un nom déjà utilisé
     */ 
    public Porte(String nom, Monde monde, Serrure serrure, Piece pieceA, Piece pieceB) 
            throws NomDEntiteDejaUtiliseDansLeMondeException {
        this(nom, monde, pieceA, pieceB);
        this.serrure = serrure;
        this.etat = Etat.VERROUILLE;
    }

    //Méthodes

    /**
     * Retourne la pièce de l'autre côté
     * @param piece la piece dont on veut obtenir l'opposée
     * @return la piece de l'autre côté de la porte
     */
    public Piece getPieceAutreCote(Piece piece) {
        if (piece.equals(this.pieceA)) {
            return this.pieceB;
        }
        if (piece.equals(this.pieceB)) {
            return this.pieceA;
        }
        return null;
    }
    /**
     * Donne l'état de la porte
     * @return l'état de la porte
     */
    public Etat getEtat() {
        return this.etat;
    }

    /**
     * Donne la serrure de la porte
     * @return la serrure de la porte
     */
    public Serrure getSerrure() {
        return this.serrure;
    }

    /**
     * Active la porte (ouverture/fermeture)
     * @throws ActivationImpossibleException la porte est verrouillée
     */
    public void activer() throws ActivationImpossibleException {
        switch (this.etat) {
            case FERME:
                this.etat = Etat.OUVERT;
                break;
            case OUVERT:
                this.etat = Etat.FERME;
                break;
            case VERROUILLE:
                throw new ActivationImpossibleException("La porte est verrouillée !");
            default:
                throw new ActivationImpossibleException("État de la porte invalide !");
        }
    }

    /**
     * Active la porte (ouverture/fermeture) avec un objet (Cle ou PiedDeBiche)
     * @param objet l'objet pour activer la porte
     * @throws ActivationImpossibleAvecObjetException si la porte n'est pas veruillée ou pas déverouillable avec cet objet
     */
    public void activerAvec(Objet objet) throws ActivationImpossibleAvecObjetException {
        if (this.serrure == null) {
            throw new ActivationImpossibleAvecObjetException("La porte n'a pas de serrure !");
        }

        if (objet instanceof Cle && this.activableAvec(objet)) {
            this.serrure.activerAvec(objet);  
            if (this.etat == Etat.VERROUILLE) {
                this.etat = Etat.OUVERT;
            } else {
                this.etat = Etat.VERROUILLE;
            }
        } else if (objet instanceof PiedDeBiche) {
            this.serrure = null;  // Détruire la serrure
            this.etat = Etat.OUVERT;
        } else {
            throw new ActivationImpossibleAvecObjetException("Impossible d'ouvrir la porte avec cet objet.");
        }
    }

    /**
     * Dit si la porte est activable avec un certain objet
     * @param objet l'objet pour activer la porte
     * @return booléen indiquant si la porte est activable avec cet objet
     */
    public boolean activableAvec(Objet objet) {
        if (objet instanceof PiedDeBiche) {
            return true;
        }
        return (this.serrure != null && this.serrure.activableAvec(objet));
    }

    @Override
    public String toString() {
        return  String.format("Porte %s [pieceA= %s,  pieceB= %s, etat= %s, serrure= %s ]",this.getNom(),this.pieceA,this.pieceB,this.getEtat(), this.getSerrure());
    }
}

