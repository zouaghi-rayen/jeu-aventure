package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * Classe concrète de fabrique pour créer les différents éléments du jeu ITIAventure.
 */
public class ITIAventureFactory extends AbstractFactory {

    /**
     * Crée un nouveau monde avec le nom donné.
     *
     * @param nom Le nom du monde à créer.
     * @return Le monde nouvellement créé.
     */
    public Monde creerMonde(String nom) {
        return new Monde(nom);
    }

    /**
     * Crée un nouveau monstre dans le monde spécifié, avec les caractéristiques données.
     *
     * @param nom Le nom du monstre.
     * @param monde Le monde auquel le monstre appartient.
     * @param pointsVie Le nombre de points de vie du monstre.
     * @param pointsForce Le niveau de force du monstre.
     * @param piece La pièce dans laquelle le monstre est initialement placé.
     * @return Le monstre créé.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public Monstre creerMonstre(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece)
            throws NomDEntiteDejaUtiliseDansLeMondeException {
        return new Monstre(nom, monde, pointsVie, pointsForce, piece);
    }

    /**
     * Crée une nouvelle pièce dans le monde spécifié.
     *
     * @param nom Le nom de la pièce.
     * @param monde Le monde auquel la pièce appartient.
     * @return La pièce créée.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public Piece creerPiece(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException {
        return new Piece(nom, monde);
    }

    /**
     * Crée une porte reliant deux pièces dans le monde spécifié.
     *
     * @param nom Le nom de la porte.
     * @param monde Le monde auquel la porte appartient.
     * @param pieceA Une des pièces reliées par la porte.
     * @param pieceB L'autre pièce reliée par la porte.
     * @return La porte créée.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public Porte creerPorte(String nom, Monde monde, Piece pieceA, Piece pieceB)
            throws NomDEntiteDejaUtiliseDansLeMondeException {
        return new Porte(nom, monde, pieceA, pieceB);
    }

    /**
     * Crée une serrure associée au monde spécifié.
     *
     * @param monde Le monde auquel la serrure appartient.
     * @return La serrure créée.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public Serrure creerSerrure(Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException {
        return new Serrure(monde);
    }

    /**
     * Crée une clé pour la serrure associée à la porte spécifiée.
     *
     * @param porte La porte pour laquelle on veut créer une clé.
     * @return La clé créée.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public Cle creerCle(Porte porte) throws NomDEntiteDejaUtiliseDansLeMondeException {
        return porte.getSerrure().creerCle();
    }
}
