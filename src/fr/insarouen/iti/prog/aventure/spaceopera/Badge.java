package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

public class Badge extends Cle
{
    protected Badge(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException 
    {
        super(nom,monde);
    }
}
