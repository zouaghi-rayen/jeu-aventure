package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.elements.structure.Piece;

import fr.insarouen.iti.prog.aventure.elements.structure.Porte;

import fr.insarouen.iti.prog.aventure.elements.vivants.Monstre;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

public abstract class AbstractFactory 
{
    public abstract Monde creerMonde(String nom);

    public abstract Monstre creerMonstre(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece) throws NomDEntiteDejaUtiliseDansLeMondeException;

    public abstract Piece creerPiece(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException;

    public abstract Porte creerPorte(String nom, Monde monde, Piece pieceA, Piece pieceB) throws NomDEntiteDejaUtiliseDansLeMondeException;

    public abstract Serrure creerSerrure(Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException;

    public abstract Cle creerCle(Porte porte) throws NomDEntiteDejaUtiliseDansLeMondeException;
}