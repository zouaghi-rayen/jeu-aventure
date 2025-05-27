package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.AbstractFactory;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * Usine abstraite spécialisée dans l’univers Space Opera.
 * 
 * Cette classe permet de créer des entités spécifiques 
 * au contexte Space Opera, comme les Galaxies, Aliens, Vaisseaux spatiaux, etc.
 */
public class ITISpaceOperaFactory extends AbstractFactory
{
    /**
     * Crée un monde de type Galaxie.
     *
     * @param nom Le nom du monde.
     * @return Un nouvel objet Galaxie.
     */
    public Monde creerMonde(String nom)
    {
        return new Galaxie(nom);
    }

    /**
     * Crée un monstre de type Alien.
     *
     * @param nom Le nom du monstre.
     * @param monde Le monde auquel appartient le monstre.
     * @param pointsVie Les points de vie du monstre.
     * @param pointsForce La force du monstre.
     * @param piece La pièce où se situe le monstre.
     * @return Un nouvel objet Alien.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public Monstre creerMonstre(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new Alien(nom, monde, pointsVie, pointsForce, piece);
    }

    /**
     * Crée une pièce de type VaisseauSpatial.
     *
     * @param nom Le nom de la pièce.
     * @param monde Le monde auquel appartient la pièce.
     * @return Un nouvel objet VaisseauSpatial.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public Piece creerPiece(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new VaisseauSpatial(nom, monde);
    }

    /**
     * Crée une porte de type Teleporteur.
     *
     * @param nom Le nom de la porte.
     * @param monde Le monde auquel appartient la porte.
     * @param pieceA La première pièce connectée.
     * @param pieceB La deuxième pièce connectée.
     * @return Un nouvel objet Teleporteur.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public Porte creerPorte(String nom, Monde monde, Piece pieceA, Piece pieceB) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new Teleporteur(nom, monde, pieceA, pieceB);
    }

    /**
     * Crée une serrure de type LecteurBadge.
     *
     * @param monde Le monde auquel appartient la serrure.
     * @return Un nouvel objet LecteurBadge.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public Serrure creerSerrure(Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new LecteurBadge(monde);
    }

    /**
     * Crée une clé pour une porte donnée.
     *
     * @param porte La porte pour laquelle la clé est créée.
     * @return Un objet Badge correspondant à la clé.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si la clé ne peut pas être créée.
     */
    public Cle creerCle(Porte porte) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        Cle cle = porte.getSerrure().creerCle();
        Badge badge = (Badge) cle;
        return badge;
    }
}
