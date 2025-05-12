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
    public EnregistreurBaseDeDonnees(String url, String utilisateur, String motDePasse) throws SQLException
    {
        super(url, utilisateur, motDePasse);
    }

    public void ecrireDansLaBDD(Object objet) throws SQLException // Ajouter un élément dans la base de données
    {

        String nomDeLaClasse = objet.getClass().getSimpleName();
        String nomDeLaTable = BaseDeDonnees.correspondanceClassesJavaTablesBDD.get(nomDeLaClasse);
        StringBuilder query = new StringBuilder();
        query.append("INSERT INTO ");
        query.append(nomDeLaTable);
        query.append(" VALUES (");
        switch(nomDeLaClasse)
        {
            case "Monde":
                Monde mondeAEnregistrer = (Monde)objet;
                query.append(mondeAEnregistrer.getNom());
                break;

            case "Piece":
                Piece pieceAEnregistrer = (Piece)objet;
                query.append(pieceAEnregistrer.getNom());
                query.append(", ");
                query.append(pieceAEnregistrer.getMonde().getNom());

                Collection<Porte> portes = pieceAEnregistrer.getPortes();
                if (!portes.isEmpty())
                {
                    StringBuilder queryPortePiece;
                    for (Porte p : portes)
                    {
                        queryPortePiece = new StringBuilder();
                        queryPortePiece.append("INSERT INTO PIECE_POSSEDE_PORTE VALUES (");
                        queryPortePiece.append(pieceAEnregistrer.getNom());
                        queryPortePiece.append(", ");
                        queryPortePiece.append(p.getNom());
                        queryPortePiece.append(", ");
                        queryPortePiece.append(pieceAEnregistrer.getMonde().getNom());
                        queryPortePiece.append(");");
                        this.prepareQuery(queryPortePiece.toString());
                        this.getPst().executeQuery();
                    }
                    
                }
                break;

            case "Porte":
                Porte porteAEnregistrer = (Porte)objet;
                query.append(porteAEnregistrer.getNom());
                query.append(", ");
                query.append(porteAEnregistrer.getEtat());
                query.append(", ");
                query.append(porteAEnregistrer.getMonde().getNom());
                break;

            case "PiedDeBiche":
                PiedDeBiche pdbAEnregistrer = (PiedDeBiche)objet;
                query.append(pdbAEnregistrer.getNom());
                query.append(", ");
                query.append(pdbAEnregistrer.estDeplacable());
                query.append(", ");
                query.append("Todo"); // A finir
                break;

            case "JoueurHumain":
                JoueurHumain jhAEnregistrer = (JoueurHumain)objet;
                query.append(jhAEnregistrer.getNom());
                query.append(", ");
                query.append(jhAEnregistrer.getPointVie());
                query.append(", ");
                query.append(jhAEnregistrer.getPointForce());
                query.append(", ");
                query.append(jhAEnregistrer.getPiece().getNom());
                query.append(", ");
                query.append(jhAEnregistrer.getMonde().getNom());



                Collection<Objet> objets = jhAEnregistrer.getObjets();
                if (!objets.isEmpty())
                {
                    StringBuilder queryPdb;
                    for (Objet o : objets)
                    {
                        if (o.getClass().getSimpleName() == "PiedDeBiche")
                        {
                            queryPdb = new StringBuilder();
                            queryPdb.append("INSERT INTO JOUEUR_POSSEDE_PIED_DE_BICHE VALUES (");
                            queryPdb.append(jhAEnregistrer.getNom());
                            queryPdb.append(", ");
                            queryPdb.append(o.getNom());
                            queryPdb.append(", ");
                            queryPdb.append(jhAEnregistrer.getPiece().getNom());
                            queryPdb.append(", ");
                            queryPdb.append(jhAEnregistrer.getMonde().getNom());
                            queryPdb.append(");");
                            this.prepareQuery(queryPdb.toString());
                            this.getPst().executeQuery();
                        }
                    }
                }

                break;

        }
        query.append(");");
        this.prepareQuery(query.toString());
        this.getPst().executeQuery();
    }

    public void enregistrerPartie(Monde m) throws SQLException
    {
        this.ecrireDansLaBDD(m);
        Collection<Entite> entites = m.getEntites();
        for (Entite entite : entites)
        {
            this.ecrireDansLaBDD(entite);
        }
    }
}