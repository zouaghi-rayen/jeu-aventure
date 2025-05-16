package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.elements.structure.Piece;

import fr.insarouen.iti.prog.aventure.elements.structure.Porte;

import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

public class ITIAventureFactory extends AbstractFactory 
{
    public Monde creerMonde(String nom)
    {
        return new Monde(nom);

    }

    public Monstre creerMonstre(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new Monstre(nom,monde,pointsVie,pointsForce,piece);
    }   

    public Piece creerPiece(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new Piece(nom,monde);
    }

    public Porte creerPorte(String nom, Monde monde, Piece pieceA, Piece pieceB) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new Porte(nom,monde,pieceA,pieceB);
    }

    public Serrure creerSerrure(Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new Serrure(monde);
    }

    public Cle creerCle(Porte porte) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return porte.getSerrure().creerCle();
    }
}