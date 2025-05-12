/**
 * Classe représentant un monstre
 */

package fr.insarouen.iti.prog.aventure.elements.vivants;


import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.Etat;

import java.util.stream.Collectors;
import java.util.List;
import java.util.ArrayList;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteFermeException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteInexistanteDansLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleAvecObjetException;

/**
 * Classe représentant un monstre
 */

public class Monstre extends Vivant {
    
    //Constructeur
     /**
     * Constructeur de la classe Monstre. Récupère certaines infos de la classe Vivant dont il extends
     * @param nom Le nom du monstre.
     * @param monde Le monde dans lequel il est
     * @param pointsVie Les points de vie.
     * @param pointsForce Les points de force.
     * @param piece La piece actuelle du monstre.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException si on essaie de créer une entié avec un nom déjà pris
     */    

    public Monstre(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom, monde, pointsVie, pointsForce, piece);
    }


    //Methodes
    /**
     * Methode qui permet d'executer un tour de monstre : il se deplace et perd un PV
     * @throws ITIAventureException levé par une méthode appelée dans cette méthode
     */
    public void executer() throws ITIAventureException{
        if (this.getPointVie() >0){
            this.setPointVie(this.getPointVie()-1);
        }

        List<Porte> portes = this.getPiece().getPortes().stream().filter(p->p.getEtat()!=Etat.VERROUILLE).collect(Collectors.toList());

        if (!(portes.isEmpty())) {
            Porte porte = portes.get(0);
            if (porte.getEtat() == Etat.FERME) {
                porte.activer();
            }
            this.franchir(porte);

            List<Objet> objetsmonstre = new ArrayList<>(this.getObjets());
            List<Objet> objetspiece = new ArrayList<>(this.getPiece().getObjets());
            
            while (!(objetspiece.isEmpty())){
                this.prendre(objetspiece.get(0));
                objetspiece.remove(0); 
            }

            while (!(objetsmonstre.isEmpty())){
                this.deposer(objetsmonstre.get(0));
                objetsmonstre.remove(0);
            }

		}
        
    }

}