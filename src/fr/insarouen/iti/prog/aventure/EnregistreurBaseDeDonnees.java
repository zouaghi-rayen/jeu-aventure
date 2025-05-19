package fr.insarouen.iti.prog.aventure;

import java.sql.* ;

import java.io.* ;

import java.util.Arrays;

import fr.insarouen.iti.prog.aventure.elements.*;

import fr.insarouen.iti.prog.aventure.elements.objets.*;

import fr.insarouen.iti.prog.aventure.elements.vivants.*;

import fr.insarouen.iti.prog.aventure.elements.structure.*;

import java.util.*;

import fr.insarouen.iti.prog.aventure.data.*;

import fr.insarouen.iti.prog.aventure.conditions.*;

public class EnregistreurBaseDeDonnees extends BaseDeDonnees implements Enregistreur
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

    public void ecrireDansLaBDD(Object objet,boolean ajoutEntites,boolean ajoutRelations) throws SQLException // Ajouter un élément dans la base de données
    {

        String nomDeLaClasse = objet.getClass().getSimpleName();
        String nomDeLaTable = EnregistreurBaseDeDonnees.correspondanceClassesJavaTablesBDD.get(nomDeLaClasse);
        StringBuilder query = new StringBuilder();
        PreparedStatement pst;
        switch(nomDeLaClasse)
        {
            case "Monde":
                Monde mondeAEnregistrer = (Monde)objet;
                if (ajoutEntites)
                {
                    query.append(String.format("INSERT INTO %s VALUES (?)",nomDeLaTable));
                    this.prepareQuery(query.toString());
                    pst = this.getPst();
                    pst.setString(1,mondeAEnregistrer.getNom());
                    pst.executeUpdate();
                }
                break;
            case "Piece":
                Piece pieceAEnregistrer = (Piece)objet;
                if (ajoutEntites)
                {
                    query.append(String.format("INSERT INTO %s VALUES (?,?)",nomDeLaTable));
                    this.prepareQuery(query.toString());
                    pst = this.getPst();
                    pst.setString(1,pieceAEnregistrer.getNom());
                    pst.setString(2,pieceAEnregistrer.getMonde().getNom());
                    pst.executeUpdate();
                }
                
                if (ajoutRelations)
                {
                    StringBuilder query1;
                    Collection<Porte> portes = pieceAEnregistrer.getPortes();
                    PreparedStatement autrePst;
                    for (Porte p : portes)
                    {
                        query1 = new StringBuilder();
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
                Porte porteAEnregistrer = (Porte)objet;
                if (ajoutEntites)
                {
                    query.append(String.format("INSERT INTO %s VALUES (?,?,?)",nomDeLaTable));
                    this.prepareQuery(query.toString());
                    pst = this.getPst();
                    pst.setString(1,porteAEnregistrer.getNom());
                    pst.setString(2,porteAEnregistrer.getEtat().toString());
                    pst.setString(3,porteAEnregistrer.getMonde().getNom());
                    pst.executeUpdate();
                }
                break;

            case "PiedDeBiche":
                PiedDeBiche pdbAEnregistrer = (PiedDeBiche)objet;
                if (ajoutEntites)
                {
                    query.append(String.format("INSERT INTO %s(nom,estDeplacable) VALUES (?,?)",nomDeLaTable));
                    this.prepareQuery(query.toString());
                    pst = this.getPst();
                    pst.setString(1,pdbAEnregistrer.getNom());
                    pst.setString(2,Boolean.toString(pdbAEnregistrer.estDeplacable()));
                    pst.executeUpdate();
                }
                
                if (ajoutRelations)
                {
                    StringBuilder queryPcp;
                    StringBuilder queryPdb;
                    Collection<Entite> entites = pdbAEnregistrer.getMonde().getEntites();
                    PreparedStatement pstPcp;
                    PreparedStatement pstPdb;
                    Piece piece;
                    for (Entite entite:entites)
                    {
                        queryPcp = new StringBuilder();
                        queryPdb = new StringBuilder();
                        queryPcp.append("INSERT INTO PIECE_CONTIENT_PDB VALUES (?,?,?)");
                        queryPdb.append(String.format("UPDATE %s SET nom_piece = ? WHERE nom = ?", nomDeLaTable));
                        if (entite instanceof Piece)
                        {
                            piece = (Piece)entite; 
                            if (piece.contientObjet(pdbAEnregistrer))
                            {
                                pstPdb = this.getConnexion().prepareStatement(queryPdb.toString());
                                pstPdb.setString(1,piece.getNom());
                                pstPdb.setString(2,pdbAEnregistrer.getNom());
                                pstPdb.executeUpdate();
                                pstPcp = this.getConnexion().prepareStatement(queryPcp.toString());
                                pstPcp.setString(1,piece.getNom());
                                pstPcp.setString(2,pdbAEnregistrer.getMonde().getNom());
                                pstPcp.setString(3,pdbAEnregistrer.getNom());
                                pstPcp.executeUpdate(); 
                            }
                        }
                    }
                }               
                break;

            case "JoueurHumain":
                JoueurHumain jhAEnregistrer = (JoueurHumain)objet;
                if (ajoutEntites)
                {
                    query.append(String.format("INSERT INTO %s VALUES (?,?,?,?,?)",nomDeLaTable));
                    this.prepareQuery(query.toString());
                    pst = this.getPst();
                    pst.setString(1,jhAEnregistrer.getNom());
                    pst.setInt(2,jhAEnregistrer.getPointVie());
                    pst.setInt(3,jhAEnregistrer.getPointForce());
                    pst.setString(4,jhAEnregistrer.getPiece().getNom());
                    pst.setString(5,jhAEnregistrer.getMonde().getNom());
                    pst.executeUpdate();
                }
                
                if (ajoutRelations)
                {
                    StringBuilder autreQuery;
                    Collection<Objet> objets = jhAEnregistrer.getObjets();
                    if (!objets.isEmpty())
                    {
                        PreparedStatement autrePst;
                        for (Objet o : objets)
                        {
                            if (o.getClass().getSimpleName().equals("PiedDeBiche"))
                            {
                                autreQuery = new StringBuilder();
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
                }
                break; 
        }
    }

    public void enregistrerPartie(Monde monde) throws SQLException
    {
        this.enregistrerEntites(monde);
        this.enregistrerRelations(monde);
    }


    public void enregistrerEntites(Monde monde) throws SQLException
    {
        this.ecrireDansLaBDD(monde,true,false);
        Collection<Entite> entites = monde.getEntites();
        for (Entite entite : entites)
        {
            this.ecrireDansLaBDD(entite,true,false);
        }
    }



    public void enregistrerRelations(Monde monde) throws SQLException
    {
        Collection<Entite> entites = monde.getEntites();
        for (Entite entite : entites)
        {
            this.ecrireDansLaBDD(entite,false,true);
        }
    }

    @Override
    public void enregistrer(Monde monde, Collection<ConditionDeFin> conditionsDeFin ) throws IOException{

    } 
}