package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.spaceopera.Badge;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;

/**
 * Représente un lecteur de badge utilisé comme serrure dans le thème Space Opera.
 *
 * Ce lecteur de badge est une serrure spéciale qui génère des badges comme clés.
 */
public class LecteurBadge extends Serrure {

    /**
     * Construit un lecteur de badge associé à un monde donné.
     *
     * @param monde La galaxie auquel appartient cette serrure.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom généré est déjà utilisé dans le monde.
     */
    public LecteurBadge(Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException {
        super(monde);
    }

    /**
     * Crée une clé de type badge associée à cette serrure.
     *
     * Si une clé n’a pas encore été créée, génère un nom unique dans le monde
     * et crée un nouveau badge correspondant.
     *
     * @return La clé badge créée, ou null si la clé existait déjà.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom généré est déjà utilisé dans le monde.
     */
    public Cle creerCle() throws NomDEntiteDejaUtiliseDansLeMondeException {
        if (nom_cle == null) {
            nom_cle = this.getMonde().genererNom("Badge");
            return new Badge(nom_cle, this.getMonde());
        }
        return null;
    }
}
