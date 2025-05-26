package fr.insarouen.iti.compilation;

import fr.insarouen.iti.prog.aventure.*;
import fr.insarouen.iti.compilation.analyseurs.AnalyseurSyntaxique;
import fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait.Affectation;
import fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait.AppelDeFonction;
import fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait.Configuration;
import fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait.Parametre;
import fr.insarouen.iti.compilation.LecteurGrammaire;
import java.io.*;

public class Main{
    public static void main(String[] args) throws Exception, Throwable{

        BufferedReader fluxTexte = new BufferedReader(new FileReader("exemple.txt"));
        AnalyseurSyntaxique analyseur = new AnalyseurSyntaxique(fluxTexte);
        //System.out.println(fluxTexte.readLine());
        Configuration config = analyseur.configuration();
        LecteurGrammaire lecteur = new LecteurGrammaire(config);
    }
}