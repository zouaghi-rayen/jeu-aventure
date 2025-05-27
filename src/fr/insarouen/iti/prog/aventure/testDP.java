package fr.insarouen.iti.prog.aventure;

import java.io.*;

import fr.insarouen.iti.prog.aventure.*;

import fr.insarouen.iti.prog.aventure.conditions.*;

import java.util.Collection;

import fr.insarouen.iti.prog.aventure.data.*;


public  class testDP
{
    public testDP(){}

    public static LecteurDescription creerLecteurDescription(String fichierLecture) throws Exception
    {
        Reader reader = new BufferedReader(new FileReader(fichierLecture));
        return new LecteurDescription(reader);
    }

    public static LecteurSerialisation creerLecteurSerialisation(String fichierLecture) throws Exception
    {
        ObjectInputStream ois = new ObjectInputStream(new FileInputStream(fichierLecture));
        return new LecteurSerialisation(ois);
    }

    public static EnregistreurSerialisation creerEnregistreurSerialisation(String fichirOuEnregistrer) throws Exception
    {
        ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(fichirOuEnregistrer)); 
        return new EnregistreurSerialisation(oos);
    }

    
    public static void main (String[] args) throws Exception
    {
        if (args.length <=1)
        {
            throw new Exception("Pas de fichiers en parametre");
        }
        LecteurDescription lect = testDP.creerLecteurDescription(args[0]);
        Monde monde = lect.getMonde();
        monde.getEntites().stream().filter(i->i.getClass().getSimpleName().equals("Piece")).forEach(t->System.out.println(t.toString()));
        System.out.println("Partie Chargée une fois");
        System.out.println(monde.toString());
        Collection<ConditionDeFin> conds = lect.getConditionsDeFin();
        
        EnregistreurSerialisation enr = testDP.creerEnregistreurSerialisation(args[1]);
        enr.enregistrer(monde,conds);
        System.out.println("Partie Enregistrée");

        LecteurSerialisation ls = testDP.creerLecteurSerialisation(args[1]);
        Monde nouveaumonde = ls.getMonde();
        System.out.println("Partie Chargée une deuxième fois");
        System.out.println(String.format("Les deux mondes sont ils egaux ? %s",nouveaumonde.toString().equals(monde.toString())));

    }
} 