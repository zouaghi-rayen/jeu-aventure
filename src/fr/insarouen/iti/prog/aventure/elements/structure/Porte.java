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
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;

/**
 * Classe représentant une porte reliant deux pièces.
 */
public class Porte extends ElementStructurel implements Activable {
    private Piece pieceA, pieceB;
    private Etat etat;
    private Serrure serrure;

    // Constructeur pour une porte sans serrure
    public Porte(String nom, Monde monde, Piece pieceA, Piece pieceB) 
            throws EntiteDejaDansUnAutreMondeException, NomDEntiteDejaUtiliseDansLeMondeException {
        super(nom, monde);
        this.pieceA = pieceA;
        this.pieceB = pieceB;
        this.etat = Etat.FERME;
        pieceA.addPorte(this);
        pieceB.addPorte(this);
    }

    // Constructeur pour une porte avec serrure
    public Porte(String nom, Monde monde, Serrure serrure, Piece pieceA, Piece pieceB) 
            throws EntiteDejaDansUnAutreMondeException, NomDEntiteDejaUtiliseDansLeMondeException {
        this(nom, monde, pieceA, pieceB);
        this.serrure = serrure;
        this.etat = Etat.VERROUILLE;
    }

    // Retourne la pièce de l'autre côté
    public Piece getPieceAutreCote(Piece piece) {
        if (piece.equals(this.pieceA)) {
            return this.pieceB;
        }
        if (piece.equals(this.pieceB)) {
            return this.pieceA;
        }
        return null;
    }

    public Etat getEtat() {
        return this.etat;
    }

    public Serrure getSerrure() {
        return this.serrure;
    }

    // Active la porte (ouverture/fermeture)
    public void activer() throws ActivationImpossibleAvecObjetException {
        switch (this.etat) {
            case FERME:
                this.etat = Etat.OUVERT;
                break;
            case OUVERT:
                this.etat = Etat.FERME;
                break;
            case VERROUILLE:
                throw new ActivationImpossibleAvecObjetException("La porte est verrouillée !");
            default:
                throw new ActivationImpossibleAvecObjetException("État de la porte invalide !");
        }
    }

    // Active la porte avec un objet (Cle ou PiedDeBiche)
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

    public boolean activableAvec(Objet objet) {
        if (objet instanceof PiedDeBiche) {
            return true;
        }
        return (this.serrure != null && this.serrure.activableAvec(objet));
    }
}
