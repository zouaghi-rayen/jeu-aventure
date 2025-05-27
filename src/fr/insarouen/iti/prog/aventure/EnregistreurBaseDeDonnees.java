/**
 * Classe responsable de l'enregistrement d'un monde et de ses entités dans une base de données.
 * Elle hérite de BaseDeDonnees pour bénéficier des fonctionnalités de connexion, et implémente l'interface Enregistreur.
 * 
 * Cette classe utilise une correspondance entre les noms de classes Java et les noms des tables en base de données
 * pour insérer dynamiquement les objets dans les tables appropriées.
 */

package fr.insarouen.iti.prog.aventure;

import java.sql.*;
import java.io.*;
import java.util.*;

import fr.insarouen.iti.prog.aventure.elements.*;
import fr.insarouen.iti.prog.aventure.elements.objets.*;
import fr.insarouen.iti.prog.aventure.elements.vivants.*;
import fr.insarouen.iti.prog.aventure.elements.structure.*;
import fr.insarouen.iti.prog.aventure.data.*;
import fr.insarouen.iti.prog.aventure.conditions.*;

public class EnregistreurBaseDeDonnees extends BaseDeDonnees implements Enregistreur {

    /** Correspondance entre les noms de classes Java et les noms de tables dans la base de données */
    private static Map<String, String> correspondanceClassesJavaTablesBDD;

    /**
     * Constructeur de la classe EnregistreurBaseDeDonnees.
     * Initialise la connexion JDBC et la correspondance des classes avec les tables.
     * 
     * @param url URL de connexion JDBC
     * @param utilisateur Nom d'utilisateur de la base de données
     * @param motDePasse Mot de passe de la base de données
     * @throws SQLException en cas de problème de connexion
     */
    public EnregistreurBaseDeDonnees(String url, String utilisateur, String motDePasse) throws SQLException {
        super(url, utilisateur, motDePasse);
        correspondanceClassesJavaTablesBDD = new HashMap<>();
        correspondanceClassesJavaTablesBDD.put("Monde", "MONDE");
        correspondanceClassesJavaTablesBDD.put("Piece", "PIECE");
        correspondanceClassesJavaTablesBDD.put("Porte", "PORTE");
        correspondanceClassesJavaTablesBDD.put("PiedDeBiche", "PIED_DE_BICHE");
        correspondanceClassesJavaTablesBDD.put("JoueurHumain", "JOUEURHUMAIN");
    }

    /**
     * Insère un objet dans la base de données, selon s'il faut ajouter ses entités et/ou ses relations.
     * 
     * @param objet Objet à insérer (Monde, Piece, Porte, etc.)
     * @param ajoutEntites true si les entités doivent être insérées
     * @param ajoutRelations true si les relations doivent être insérées
     * @throws SQLException en cas d'erreur SQL
     */
    public void ecrireDansLaBDD(Object objet, boolean ajoutEntites, boolean ajoutRelations) throws SQLException {
        String nomDeLaClasse = objet.getClass().getSimpleName();
        String nomDeLaTable = correspondanceClassesJavaTablesBDD.get(nomDeLaClasse);
        StringBuilder query = new StringBuilder();
        PreparedStatement pst;

        switch (nomDeLaClasse) {
            case "Monde":
                Monde monde = (Monde) objet;
                if (ajoutEntites) {
                    query.append(String.format("INSERT INTO %s VALUES (?)", nomDeLaTable));
                    this.prepareQuery(query.toString());
                    pst = this.getPst();
                    pst.setString(1, monde.getNom());
                    pst.executeUpdate();
                }
                break;

            case "Piece":
                Piece piece = (Piece) objet;
                if (ajoutEntites) {
                    query.append(String.format("INSERT INTO %s VALUES (?,?)", nomDeLaTable));
                    this.prepareQuery(query.toString());
                    pst = this.getPst();
                    pst.setString(1, piece.getNom());
                    pst.setString(2, piece.getMonde().getNom());
                    pst.executeUpdate();
                }

                if (ajoutRelations) {
                    Collection<Porte> portes = piece.getPortes();
                    for (Porte p : portes) {
                        StringBuilder query1 = new StringBuilder("INSERT INTO PIECE_POSSEDE_PORTE VALUES (?,?,?)");
                        PreparedStatement autrePst = this.getConnexion().prepareStatement(query1.toString());
                        autrePst.setString(1, piece.getNom());
                        autrePst.setString(2, p.getNom());
                        autrePst.setString(3, piece.getMonde().getNom());
                        autrePst.executeUpdate();
                    }
                }
                break;

            case "Porte":
                Porte porte = (Porte) objet;
                if (ajoutEntites) {
                    query.append(String.format("INSERT INTO %s VALUES (?,?,?)", nomDeLaTable));
                    this.prepareQuery(query.toString());
                    pst = this.getPst();
                    pst.setString(1, porte.getNom());
                    pst.setString(2, porte.getEtat().toString());
                    pst.setString(3, porte.getMonde().getNom());
                    pst.executeUpdate();
                }
                break;

            case "PiedDeBiche":
                PiedDeBiche pdb = (PiedDeBiche) objet;
                if (ajoutEntites) {
                    query.append(String.format("INSERT INTO %s(nom,estDeplacable) VALUES (?,?)", nomDeLaTable));
                    this.prepareQuery(query.toString());
                    pst = this.getPst();
                    pst.setString(1, pdb.getNom());
                    pst.setString(2, Boolean.toString(pdb.estDeplacable()));
                    pst.executeUpdate();
                }

                if (ajoutRelations) {
                    Collection<Entite> entites = pdb.getMonde().getEntites();
                    for (Entite entite : entites) {
                        if (entite instanceof Piece) {
                            Piece pieceCible = (Piece) entite;
                            if (pieceCible.contientObjet(pdb)) {
                                String queryPdb = String.format("UPDATE %s SET nom_piece = ? WHERE nom = ?", nomDeLaTable);
                                PreparedStatement pstPdb = this.getConnexion().prepareStatement(queryPdb);
                                pstPdb.setString(1, pieceCible.getNom());
                                pstPdb.setString(2, pdb.getNom());
                                pstPdb.executeUpdate();

                                String queryPcp = "INSERT INTO PIECE_CONTIENT_PDB VALUES (?,?,?)";
                                PreparedStatement pstPcp = this.getConnexion().prepareStatement(queryPcp);
                                pstPcp.setString(1, pieceCible.getNom());
                                pstPcp.setString(2, pdb.getMonde().getNom());
                                pstPcp.setString(3, pdb.getNom());
                                pstPcp.executeUpdate();
                            }
                        }
                    }
                }
                break;

            case "JoueurHumain":
                JoueurHumain joueur = (JoueurHumain) objet;
                if (ajoutEntites) {
                    query.append(String.format("INSERT INTO %s VALUES (?,?,?,?,?)", nomDeLaTable));
                    this.prepareQuery(query.toString());
                    pst = this.getPst();
                    pst.setString(1, joueur.getNom());
                    pst.setInt(2, joueur.getPointVie());
                    pst.setInt(3, joueur.getPointForce());
                    pst.setString(4, joueur.getPiece().getNom());
                    pst.setString(5, joueur.getMonde().getNom());
                    pst.executeUpdate();
                }

                if (ajoutRelations) {
                    Collection<Objet> objets = joueur.getObjets();
                    for (Objet o : objets) {
                        if (o instanceof PiedDeBiche) {
                            String autreQuery = "INSERT INTO JOUEUR_POSSEDE_PIED_DE_BICHE VALUES (?,?,?,?)";
                            PreparedStatement autrePst = this.getConnexion().prepareStatement(autreQuery);
                            autrePst.setString(1, joueur.getNom());
                            autrePst.setString(2, o.getNom());
                            autrePst.setString(3, joueur.getPiece().getNom());
                            autrePst.setString(4, joueur.getMonde().getNom());
                            autrePst.executeUpdate();
                        }
                    }
                }
                break;
        }
    }

    /**
     * Enregistre toutes les entités et relations d'un monde dans la base de données.
     * 
     * @param monde Le monde à enregistrer
     * @throws SQLException en cas d'erreur SQL
     */
    public void enregistrerPartie(Monde monde) throws SQLException {
        this.enregistrerEntites(monde);
        this.enregistrerRelations(monde);
    }

    /**
     * Enregistre uniquement les entités du monde.
     * 
     * @param monde Le monde dont les entités doivent être enregistrées
     * @throws SQLException en cas d'erreur SQL
     */
    public void enregistrerEntites(Monde monde) throws SQLException {
        this.ecrireDansLaBDD(monde, true, false);
        Collection<Entite> entites = monde.getEntites();
        for (Entite entite : entites) {
            this.ecrireDansLaBDD(entite, true, false);
        }
    }

    /**
     * Enregistre uniquement les relations entre entités du monde.
     * 
     * @param monde Le monde dont les relations doivent être enregistrées
     * @throws SQLException en cas d'erreur SQL
     */
    public void enregistrerRelations(Monde monde) throws SQLException {
        Collection<Entite> entites = monde.getEntites();
        for (Entite entite : entites) {
            this.ecrireDansLaBDD(entite, false, true);
        }
    }

    /**
     * Enregistrement d'un monde avec ses conditions de fin.
     * 
     * @param monde Le monde à enregistrer
     * @param conditionsDeFin Les conditions de fin associées au monde
     * @throws IOException si une erreur d'entrée/sortie survient
     */
    @Override
    public void enregistrer(Monde monde, Collection<ConditionDeFin> conditionsDeFin) throws IOException {
        // Méthode non implémentée
    }
}
