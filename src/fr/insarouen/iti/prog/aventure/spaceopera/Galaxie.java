package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.Monde;

/**
 * Représente une galaxie dans le thème Space Opera du jeu Aventure.
 *
 * Une galaxie est une spécialisation de la classe Monde, pouvant contenir
 * des pièces, des entités vivantes ou non, et des portes, selon les règles de l'univers.
 */
public class Galaxie extends Monde {

    /**
     * Construit une galaxie avec le nom spécifié.
     *
     * @param nom Le nom de la galaxie.
     */
    public Galaxie(String nom) {
        super(nom);
    }
}
