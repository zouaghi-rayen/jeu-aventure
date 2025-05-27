package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * Représente un Alien dans l’univers Space Opera.
 * 
 * Cette classe étend la classe Monstre et modélise un monstre spécifique, un Alien.
 */
public class Alien extends Monstre {

    /**
     * Construit un Alien avec un nom, des points de vie, des points de force,
     * un vaisseau d’appartenance et la galaxie auquel il appartient.
     *
     * @param nom Le nom de l’Alien.
     * @param monde La galaxie auquel appartient l’Alien.
     * @param pointsVie Le nombre de points de vie de l’Alien.
     * @param pointsForce La force de l’Alien.
     * @param piece Le vaisseau où se trouve l’Alien.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public Alien(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece) throws NomDEntiteDejaUtiliseDansLeMondeException {
        super(nom, monde, pointsVie, pointsForce, piece);
    }
}
