package fr.insarouen.iti.prog.aventure;

import java.sql.* ;

import java.io.* ;

import java.util.Arrays;

import fr.insarouen.iti.prog.aventure.elements.*;

import fr.insarouen.iti.prog.aventure.elements.objets.*;

import fr.insarouen.iti.prog.aventure.elements.vivants.*;

import fr.insarouen.iti.prog.aventure.elements.structure.*;

import java.util.*;

public class EnregistreurBaseDeDonnees extends BaseDeDonnees
{
    private static Map<String,String> correspondanceClassesJavaTablesBDD;

    public EnregistreurBaseDeDonnees(String url, String utilisateur, String motDePasse) throws SQLException
    {
        super(url, utilisateur, motDePasse);
        EnregistreurBaseDeDonnees.correspondanceClassesJavaTablesBDD = new HashMap<>();
        EnregistreurBaseDeDonnees.correspondanceClassesJavaTablesBDD.put("Monde","MONDE");
        EnregistreurBaseDeDonnees.correspondanceClassesJavaTablesBDD.put("Piece","PIECE");
        EnregistreurBaseDeDonnees.correspondanceClassesJavaTablesBDD.put("Porte","PORTE");
        EnregistreurBaseDeDonnees.correspondanceClassesJavaTablesBDD.put("PiedDeBiche","PIED_DE_BICHE");
        EnregistreurBaseDeDonnees.correspondanceClassesJavaTablesBDD.put("JoueurHumain","JOUEURHUMAIN");
    }

    public void ecrireDansLaBDD(Object objet) throws SQLException // Ajouter un élément dans la base de données
    {

        String nomDeLaClasse = objet.getClass().getSimpleName();
        String nomDeLaTable = EnregistreurBaseDeDonnees.correspondanceClassesJavaTablesBDD.get(nomDeLaClasse);
        StringBuilder query = new StringBuilder();
        PreparedStatement pst;
        switch(nomDeLaClasse)
        {
            case "Monde":
                query.append(String.format("INSERT INTO %s VALUES (?)",nomDeLaTable));
                this.prepareQuery(query.toString());
                pst = this.getPst();
                Monde mondeAEnregistrer = (Monde)objet;
                pst.setString(1,mondeAEnregistrer.getNom());
                pst.executeUpdate();
                break;

            case "Piece":
                query.append(String.format("INSERT INTO %s VALUES (?,?)",nomDeLaTable));
                this.prepareQuery(query.toString());
                pst = this.getPst();
                Piece pieceAEnregistrer = (Piece)objet;
                pst.setString(1,pieceAEnregistrer.getNom());
                pst.setString(2,pieceAEnregistrer.getMonde().getNom());
                pst.executeUpdate();

                StringBuilder query1 = new StringBuilder();
                Collection<Porte> portes = pieceAEnregistrer.getPortes();
                if (!portes.isEmpty())
                {
                    PreparedStatement autrePst;
                    for (Porte p : portes)
                    {
                        query1.append("INSERT INTO PIECE_POSSEDE_PORTE VALUES (?,?,?)");
                        autrePst = this.getConnexion().prepareStatement(query1.toString());
                        autrePst.setString(1,pieceAEnregistrer.getNom());
                        autrePst.setString(2,p.getNom());
                        autrePst.setString(3,pieceAEnregistrer.getMonde().getNom());
                        autrePst.executeUpdate();
                    }
                }
                break;

            case "Porte":
                query.append(String.format("INSERT INTO %s VALUES (?,?,?)",nomDeLaTable));
                this.prepareQuery(query.toString());
                pst = this.getPst();
                Porte porteAEnregistrer = (Porte)objet;
                pst.setString(1,porteAEnregistrer.getNom());
                pst.setString(2,porteAEnregistrer.getEtat().toString());
                pst.setString(3,porteAEnregistrer.getMonde().getNom());
                pst.executeUpdate();
                break;

            case "PiedDeBiche":
                query.append(String.format("INSERT INTO %s VALUES (?,?,?)",nomDeLaTable));
                this.prepareQuery(query.toString());
                pst = this.getPst();
                PiedDeBiche pdbAEnregistrer = (PiedDeBiche)objet;
                pst.setString(1,pdbAEnregistrer.getNom());
                pst.setString(2,Boolean.toString(pdbAEnregistrer.estDeplacable()));
                StringBuilder query2 = new StringBuilder();
                Collection<Entite> entites = pdbAEnregistrer.getMonde().getEntites();
                PreparedStatement pst1;
                for (Entite entite:entites)
                {
                    query2.append("INSERT INTO PIECE_CONTIENT_PDB VALUES (?,?,?)");
                    if (entite instanceof Piece)
                    {
                        if (((Piece)entite).contientObjet(pdbAEnregistrer))
                        {
                            pst.setString(3,entite.getNom());
                            pst.executeUpdate();
                            pst1 = this.getConnexion().prepareStatement(query2.toString());
                            pst1.setString(1,entite.getNom());
                            pst1.setString(2,pdbAEnregistrer.getNom());
                            pst1.setString(3,pdbAEnregistrer.getNom());
                            pst1.executeUpdate(); 
                        }
                    }
                }
                break;

            case "JoueurHumain":
                query.append(String.format("INSERT INTO %s VALUES (?,?,?,?,?)",nomDeLaTable));
                this.prepareQuery(query.toString());
                pst = this.getPst();
                JoueurHumain jhAEnregistrer = (JoueurHumain)objet;
                pst.setString(1,jhAEnregistrer.getNom());
                pst.setInt(2,jhAEnregistrer.getPointVie());
                pst.setInt(3,jhAEnregistrer.getPointForce());
                pst.setString(4,jhAEnregistrer.getPiece().getNom());
                pst.setString(5,jhAEnregistrer.getMonde().getNom());
                pst.executeUpdate();

                StringBuilder autreQuery = new StringBuilder();
                Collection<Objet> objets = jhAEnregistrer.getObjets();
                if (!objets.isEmpty())
                {
                    PreparedStatement autrePst;
                    for (Objet o : objets)
                    {
                        if (o.getClass().getSimpleName().equals("PiedDeBiche"))
                        {
                            autreQuery.append(String.format("INSERT INTO JOUEUR_POSSEDE_PIED_DE_BICHE VALUES (?,?,?,?)"));
                            autrePst = this.getConnexion().prepareStatement(autreQuery.toString());
                            autrePst.setString(1,jhAEnregistrer.getNom());
                            autrePst.setString(2,o.getNom());
                            autrePst.setString(3,jhAEnregistrer.getPiece().getNom());
                            autrePst.setString(4,jhAEnregistrer.getMonde().getNom());
                            autrePst.executeUpdate();
                        }
                    }
                } 
                break; 
        }
    }

    public void enregistrerPartie(Monde monde) throws SQLException
    {
        this.ecrireDansLaBDD(monde);
        Collection<Entite> entites = monde.getEntites();
        for (Entite entite : entites)
        {
            this.ecrireDansLaBDD(entite);
        }
    }
}