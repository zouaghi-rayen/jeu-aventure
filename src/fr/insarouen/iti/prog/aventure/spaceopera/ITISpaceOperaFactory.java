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
    public Galaxie creerMonde(String nom)
    {
        return new Galaxie(nom);

    }

    public Alien creerMonstre(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new Alien(nom,monde,pointsVie,pointsForce,piece);

    }

    public VaisseauSpatial creerPiece(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new VaisseauSpatial(nom,monde);

    }

    public Teleporteur creerPorte(String nom, Monde monde, Piece pieceA, Piece pieceB) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new Teleporteur(nom,monde,pieceA,pieceB);

    }

    public LecteurBadge creerSerrure(Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return new LecteurBadge(monde);

    }

    public Badge creerCle(Porte porte) throws NomDEntiteDejaUtiliseDansLeMondeException
    {
        return (Badge)porte.getSerrure().creerCle();

    }
}

