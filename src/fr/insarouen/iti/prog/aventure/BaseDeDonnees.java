package fr.insarouen.iti.prog.aventure;
import java.sql.* ;

import java.io.* ;

import java.util.Arrays;

import java.util.Map;

import java.util.HashMap;

public class BaseDeDonnees 
{
    private String url;
    private String utilisateur;
    private String motDePasse;
    private Connection connexion;
    private PreparedStatement pst;
    protected static Map<String,String> correspondanceClassesJavaTablesBDD ;

    public void setPst(PreparedStatement pst)
    {
        this.pst = pst;
    }

    public PreparedStatement getPst()
    {
        return this.pst;
    }
    
    public BaseDeDonnees(String url, String utilisateur, String motDePasse) throws SQLException // Initialiser la connextion à la BDD
    {
        this.url = url;
        this.utilisateur = utilisateur;
        this.motDePasse = motDePasse;
        this.connexion = DriverManager.getConnection(url,utilisateur,motDePasse);
        BaseDeDonnees.correspondanceClassesJavaTablesBDD = new HashMap<>();
        BaseDeDonnees.correspondanceClassesJavaTablesBDD.put("Monde","MONDE");
        BaseDeDonnees.correspondanceClassesJavaTablesBDD.put("Piece","PIECE");
        BaseDeDonnees.correspondanceClassesJavaTablesBDD.put("Porte","PORTE");
        BaseDeDonnees.correspondanceClassesJavaTablesBDD.put("PiedDeBiche","PIED_DE_BICHE");
        BaseDeDonnees.correspondanceClassesJavaTablesBDD.put("JoueurHumain","JOUEURHUMAIN");
    }
    

    public void prepareQuery(String query) throws SQLException // Préparer une Query
    {
        this.pst = this.connexion.prepareStatement(query);
    }

    
    public void closeBaseDeDonnees() throws SQLException // Fermer la connexion à la BDD
    {
        this.pst.close();
        this.connexion.close();
    }

}

