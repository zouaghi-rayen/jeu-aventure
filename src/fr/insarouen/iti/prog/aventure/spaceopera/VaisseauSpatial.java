package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * Représente un vaisseau spatial dans le thème Space Opera du jeu Aventure.
 *
 * Un vaisseau spatial est une pièce particulière pouvant faire partie d’un monde galactique.
 */
public class VaisseauSpatial extends Piece {

    /**
     * Construit un vaisseau spatial avec un nom donné dans un monde.
     *
     * @param nom    Le nom du vaisseau spatial.
     * @param monde  La galaxie auquel appartient ce vaisseau spatial.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException si le nom est déjà utilisé dans la galaxie.
     */
    public VaisseauSpatial(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException {
        super(nom, monde);
    }
}
