package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * Classe abstraite définissant une fabrique pour créer les entités du jeu d'aventure.
 */
public abstract class AbstractFactory {

    /**
     * Crée un nouveau monde avec le nom spécifié.
     *
     * @param nom Le nom du monde à créer.
     * @return Le monde créé.
     */
    public abstract Monde creerMonde(String nom);

    /**
     * Crée un monstre avec le nom, les points de vie, de force, le monde et la pièce donnés.
     *
     * @param nom Le nom du monstre.
     * @param monde Le monde auquel appartient le monstre.
     * @param pointsVie Les points de vie du monstre.
     * @param pointsForce Les points de force du monstre.
     * @param piece La pièce dans laquelle se trouve le monstre.
     * @return Le monstre créé.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public abstract Monstre creerMonstre(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece) throws NomDEntiteDejaUtiliseDansLeMondeException;

    /**
     * Crée une nouvelle pièce dans le monde spécifié.
     *
     * @param nom Le nom de la pièce.
     * @param monde Le monde auquel appartient la pièce.
     * @return La pièce créée.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public abstract Piece creerPiece(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException;

    /**
     * Crée une porte reliant deux pièces dans un monde.
     *
     * @param nom Le nom de la porte.
     * @param monde Le monde dans lequel la porte est créée.
     * @param pieceA Une des deux pièces connectées.
     * @param pieceB L'autre pièce connectée.
     * @return La porte créée.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public abstract Porte creerPorte(String nom, Monde monde, Piece pieceA, Piece pieceB) throws NomDEntiteDejaUtiliseDansLeMondeException;

    /**
     * Crée une serrure associée à un monde.
     *
     * @param monde Le monde auquel appartient la serrure.
     * @return La serrure créée.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public abstract Serrure creerSerrure(Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException;

    /**
     * Crée une clé associée à une porte verrouillée.
     *
     * @param porte La porte que la clé ouvre.
     * @return La clé créée.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException Si le nom est déjà utilisé dans le monde.
     */
    public abstract Cle creerCle(Porte porte) throws NomDEntiteDejaUtiliseDansLeMondeException;
}
