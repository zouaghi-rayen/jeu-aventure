/**
 * Classe représentant un monstre
 */

package fr.insarouen.iti.prog.aventure.elements.vivants;


import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;

import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
import java.util.Collection;
import java.util.Collections;
import java.util.stream.Collectors;
import java.util.List;
import java.util.ArrayList;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteFermeException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteInexistanteDansLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.vivants.ObjetNonPossedeParLeVivantException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleAvecObjetException;

/**
 * Classe représentant un monstre
 */

public class Monstre extends Vivant {
    
    //Constructeur
    

    public Monstre(String nom, Monde monde, int PV, int PF, Piece piece, Objet ... objets ) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException, VivantAbsentDeLaPieceException{
        super(nom, monde, PV, PF, piece, objets);
    }


    public void executer() throws VivantAbsentDeLaPieceException, PorteFermeException, PorteInexistanteDansLaPieceException, ActivationImpossibleAvecObjetException, ObjetAbsentDeLaPieceException, ObjetNonPossedeParLeVivantException, ObjetNonDeplacableException{
        if (this.getPV() >0){
            this.setPV(this.getPV()-1);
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