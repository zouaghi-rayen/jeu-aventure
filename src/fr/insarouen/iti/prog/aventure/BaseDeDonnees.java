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
    
    public BaseDeDonnees(String url, String utilisateur, String motDePasse) throws SQLException // Initialiser la connextion à la BDD
    {
        this.url = url;
        this.utilisateur = utilisateur;
        this.motDePasse = motDePasse;
        this.connexion = DriverManager.getConnection(url,utilisateur,motDePasse);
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

    public String getUrl()
    {
        return this.url;
    }

    public String getUtilisateur()
    {
        return this.utilisateur;
    }

    public String getMotDePasse()
    {
        return this.motDePasse;
    }

    public Connection getConnexion()
    {
        return this.connexion;
    }

    public PreparedStatement getPst()
    {
        return this.pst;
    }

    public void setPst(PreparedStatement pst)
    {
        this.pst = pst;
    }

}

