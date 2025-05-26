package fr.insarouen.iti.compilation;

import fr.insarouen.iti.compilation.analyseurs.AnalyseurSyntaxique;
import fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait.Configuration;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.Entite;

import java.io.*;

public class Main {

    public static void main(String[] args) throws Exception{
        try {
            String nom_fichier = args[0];
            BufferedReader fluxTexte = new BufferedReader(new FileReader(nom_fichier));
            AnalyseurSyntaxique analyseur = new AnalyseurSyntaxique(fluxTexte);
            Configuration config = analyseur.configuration();
            LecteurGrammaire lecteurGrammaire = new LecteurGrammaire(config);

            Monde monde = lecteurGrammaire.getMonde();

            System.out.println("Nom du monde : " + monde.getNom());
            System.out.println("Nombre d'entités : " + monde.getEntites().size());

            for (Entite entite : monde.getEntites()) {
                if (entite instanceof Piece) {
                    Piece piece = (Piece) entite;
                    System.out.println(piece.getNom() +"\n");
                }
            }

            for (ConditionDeFin cdf : lecteurGrammaire.getConditionsDeFin()) {
                System.out.println("Condition de fin : " + cdf.toString());
            }

        } catch (Throwable e) {
            e.printStackTrace();
        }
    }
}
