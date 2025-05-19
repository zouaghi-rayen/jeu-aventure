package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.AbstractFactory;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.elements.structure.Piece;

import fr.insarouen.iti.prog.aventure.elements.structure.Porte;

import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

public class ITISpaceOperaFactory extends AbstractFactory
{
    public Monde creerMonde(String nom)
    {
        return new Galaxie(nom);

    }

    public Monstre creerMonstre(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new Alien(nom,monde,pointsVie,pointsForce,piece);

    }

    public Piece creerPiece(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new VaisseauSpatial(nom,monde);

    }

    public Porte creerPorte(String nom, Monde monde, Piece pieceA, Piece pieceB) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new Teleporteur(nom,monde,pieceA,pieceB);

    }

    public Serrure creerSerrure(Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new LecteurBadge(monde);

    }

    public Cle creerCle(Porte porte) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        Cle cle = porte.getSerrure().creerCle();
        Badge badge = (Badge)cle;
        return badge;

    }
}

