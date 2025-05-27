package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * Représente un badge qui sert de clé dans l’univers Space Opera.
 * 
 * Cette classe étend la classe Cle et modélise un badge spécifique.
 */
public class Badge extends Cle {

    /**
     * Construit un badge avec un nom donné dans un monde donné.
     *
     * @param nom Le nom du badge.
     * @param monde La galaxie auquel le badge appartient.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    protected Badge(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException {
        super(nom, monde);
    }
}
