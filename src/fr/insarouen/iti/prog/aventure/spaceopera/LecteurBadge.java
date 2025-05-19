package fr.insarouen.iti.prog.aventure.spaceopera;

import fr.insarouen.iti.prog.aventure.Monde;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

import fr.insarouen.iti.prog.aventure.spaceopera.Badge;

import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;


public class LecteurBadge extends Serrure
{
    public LecteurBadge(Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException 
    {
        super(monde);
    }
    public Cle creerCle() throws NomDEntiteDejaUtiliseDansLeMondeException{
        if (nom_cle==null){
            nom_cle=this.getMonde().genererNom("Badge");
            return new Badge(nom_cle,this.getMonde());
        }
        return null;
    }
}
