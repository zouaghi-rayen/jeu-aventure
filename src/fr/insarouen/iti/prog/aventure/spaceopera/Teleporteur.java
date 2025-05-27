package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * Représente un téléporteur dans le thème Space Opera du jeu Aventure.
 *
 * Un téléporteur est une porte spéciale reliant deux pièces distinctes,
 * permettant un déplacement immédiat entre elles.
 */
public class Teleporteur extends Porte {

    /**
     * Construit un téléporteur reliant deux vaisseaux dans un monde donné.
     *
     * @param nom     Le nom du téléporteur.
     * @param monde   La galaxie dans lequel le téléporteur existe.
     * @param pieceA  La première pièce connectée.
     * @param pieceB  La seconde pièce connectée.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException si le nom du téléporteur est déjà utilisé dans le monde.
     */
    public Teleporteur(String nom, Monde monde, Piece pieceA, Piece pieceB) throws NomDEntiteDejaUtiliseDansLeMondeException {
        super(nom, monde, pieceA, pieceB);
    }
}
