package fr.insarouen.iti.compilation;

import fr.insarouen.iti.prog.aventure.*;
import fr.insarouen.iti.compilation.analyseurs.AnalyseurSyntaxique;
import fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait.Configuration;
import java.io.*;
import fr.insarouen.iti.compilation.LecteurGrammaire;

public class Main{
    public static void main(String[] args) throws Exception{
        BufferedReader fluxTexte = new BufferedReader(new FileReader("exemple.txt"));
        AnalyseurSyntaxique analyseur = new AnalyseurSyntaxique(fluxTexte);
        System.out.println(fluxTexte.read());
        Configuration config = analyseur.configuration();
        System.out.println(config);
        LecteurGrammaire lecteur = new LecteurGrammaire();

    }
}