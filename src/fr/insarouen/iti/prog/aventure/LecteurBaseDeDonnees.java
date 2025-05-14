package fr.insarouen.iti.prog.aventure;

import java.sql.* ;

import java.io.* ;

import java.util.Arrays;

import fr.insarouen.iti.prog.aventure.elements.*;

import fr.insarouen.iti.prog.aventure.elements.objets.*;

import fr.insarouen.iti.prog.aventure.elements.vivants.*;

import fr.insarouen.iti.prog.aventure.elements.structure.*;

import java.util.*;

public class LecteurBaseDeDonnees extends BaseDeDonnees
{

    private static Map<String,String> correspondanceTablesBDDClassesJava ;

    private Monde monde;
    
    public LecteurBaseDeDonnees(String url, String utilisateur, String motDePasse) throws SQLException
    {
        super(url,utilisateur,motDePasse);
        LecteurBaseDeDonnees.correspondanceTablesBDDClassesJava = new HashMap<>();
        LecteurBaseDeDonnees.correspondanceTablesBDDClassesJava.put("MONDE","Monde");
        LecteurBaseDeDonnees.correspondanceTablesBDDClassesJava.put("PIECE","Piece");
        LecteurBaseDeDonnees.correspondanceTablesBDDClassesJava.put("PORTE","Porte");
        LecteurBaseDeDonnees.correspondanceTablesBDDClassesJava.put("PIED_DE_BICHE","PiedDeBiche");
        LecteurBaseDeDonnees.correspondanceTablesBDDClassesJava.put("JOUEURHUMAIN","JoueurHumain");
    }


    public ArrayList<Object> lireObjets(String nomDeLaTable) throws SQLException, ObjetAbsentDeLaPieceException, ObjetNonDeplacableException, NomDEntiteDejaUtiliseDansLeMondeException,EntiteDejaDansUnAutreMondeException
    {
        StringBuilder query = new StringBuilder();
        query.append(String.format("SELECT * FROM %s;",nomDeLaTable));
        this.prepareQuery(query.toString());
        ResultSet table = this.getPst().executeQuery();
        ResultSetMetaData metaData = table.getMetaData();
        int nombreDAttributs = metaData.getColumnCount();

        String nom, nom_piece, nom_monde;

        ArrayList<Object> resultat = new ArrayList<Object>();

        while (table.next())
        {
            switch (nomDeLaTable)
            {
                case "MONDE":
                    nom = table.getString("nom");
                    Monde monde = new Monde(nom);
                    resultat.add(monde);
                    break;
                    
                
                case "PIECE":
                    nom = table.getString("nom");
                    nom_monde = table.getString("nom_monde");
                    resultat.add(nom);
                    break;

                case "PORTE":
                    nom = table.getString("nom");
                    String etat = table.getString("etat");
                    nom_monde = table.getString("nom_monde");
                    String[] porte = {nom,etat};
                    resultat.add(porte);
                    break;

                case "JOUEURHUMAIN":
                    nom = table.getString("nom");
                    int pointsVie = table.getInt("pointsdevie");
                    int pointsForce = table.getInt("pointsdeforce");
                    nom_piece = table.getString("nom_piece");
                    nom_monde = table.getString("nom_monde");
                    Piece piecehumain = (Piece)this.monde.getEntite(nom_piece);
                    JoueurHumain joueur = new JoueurHumain(nom,this.monde,pointsVie,pointsForce,piecehumain);
                    resultat.add(joueur);
                    break;
                
                case "PIED_DE_BICHE":
                    nom = table.getString("nom");
                    String estDeplacable = table.getString("estDeplacable");
                    nom_piece = table.getString("nom_piece"); 
                    PiedDeBiche pdb = new PiedDeBiche(nom, this.monde);
                    resultat.add(pdb);
                    break;

                case "JOUEUR_POSSEDE_PIED_DE_BICHE":
                    String nom_joueur = table.getString("nom_joueur");  
                    String nom_pdb = table.getString("nom_pdb");
                    String[] res = {nom_joueur,nom_pdb};
                    resultat.add(res);
                    break;
                
                case "PIECE_POSSEDE_PORTE":
                    String nom_piece1 = table.getString("nom_piece1");  
                    String nom_piece2 = table.getString("nom_piece2");  
                    String nom_porte = table.getString("nom_porte");
                    String[] resppp = {nom_piece1,nom_piece2,nom_porte};
                    resultat.add(resppp);
                    break;

                case "PIECE_CONTIENT_PDB":
                    String nom_piece_pdb = table.getString("nom_piece");  
                    String nom_pdb_piece = table.getString("nom_pdb");
                    String[] rescpdb = {nom_piece_pdb,nom_pdb_piece};
                    resultat.add(rescpdb);
                    break;

            }
        }
        return resultat;
    }

    public Monde getMonde() throws SQLException, ObjetAbsentDeLaPieceException, ObjetNonDeplacableException, NomDEntiteDejaUtiliseDansLeMondeException,EntiteDejaDansUnAutreMondeException
    {   
        // Monde
        Monde monde = (Monde)(lireObjets("MONDE").get(0));
        this.monde = monde;

        // Pieces
        ArrayList<Object> piecesObj = lireObjets("PIECE");
        for (Object piece : piecesObj){
            String nompiece = (String)piece;
            Piece piecemonde = new Piece(nompiece,this.monde);
        }

        // Portes
        ArrayList<Object> portesObj = lireObjets("PORTE");
        HashMap<String,Etat> lesPortes = new HashMap<String,Etat>();
        for (Object porte : portesObj){
            String[] portestr = (String[])porte;
            String etatswitch = portestr[1];
            Etat etatporte = Etat.FERME;
            switch (etatswitch.toUpperCase()){
                        case "FERME":  
                            etatporte = Etat.FERME;
                        case "OUVERT":
                            etatporte = Etat.OUVERT;
                        case "VERROUILLE":
                            etatporte = Etat.VERROUILLE;
                        case "DEVERROUILLE":
                            etatporte = Etat.DEVERROUILLE;
                    }
            lesPortes.put(portestr[0],etatporte);
        }

        // Joueurs Humain
        ArrayList<Object> joueursObj = lireObjets("JOUEURHUMAIN");
        /*
        for (Object joueur : joueursObj){
            monde.ajouter((JoueurHumain)joueur);
        }*/

        // Pieds de Biche
        ArrayList<Object> pdbObj = lireObjets("PIED_DE_BICHE");
        /*
        for (Object pdb : pdbObj){
            monde.ajouter((PiedDeBiche)pdb);
        }*/

        // Liaison Piece Porte
        ArrayList<Object> piecePossedePortes = lireObjets("PIECE_POSSEDE_PORTE");
        for (Object piecePorte : piecePossedePortes){
            String[] piecePortestr = (String[])piecePorte;
            String nomPiece1 = piecePortestr[0];
            String nomPiece2 = piecePortestr[1];
            String nomPorte = piecePortestr[2];
            Piece piece1 = (Piece)this.monde.getEntite(nomPiece1);
            Piece piece2 = (Piece)this.monde.getEntite(nomPiece2);
            Etat etatPorte = lesPortes.get(nomPorte); // Voir pour un setEtat
            Porte vraiePorte = new Porte(nomPorte,this.monde,piece1,piece2);
            monde.ajouter(vraiePorte);

        }
        // Liaison piece pdb
        ArrayList<Object> pieceContientPDB = lireObjets("PIECE_CONTIENT_PDB");
        for (Object piecePDB : pieceContientPDB){
            String[] piecePDBstr = (String[])piecePDB;
            String nomPiece = piecePDBstr[0];
            String nomPDB = piecePDBstr[1];
            Piece piece = (Piece)this.monde.getEntite(nomPiece);
            PiedDeBiche pdb = (PiedDeBiche)this.monde.getEntite(nomPDB);
            piece.deposer(pdb);
        }

        // Liaison joueur pdb
        ArrayList<Object> jPpdbs = lireObjets("JOUEUR_POSSEDE_PIED_DE_BICHE");
        for (Object jPpdb : jPpdbs){
            String[] jPpdbstr = (String[])jPpdb;
            String nomJoueur = jPpdbstr[0];
            String nomPdb = jPpdbstr[1];
            JoueurHumain joueur = (JoueurHumain)this.monde.getEntite(nomJoueur);
            joueur.prendre(nomPdb);
        }

        return monde;
    }

    



    /*public Object[][] lireAPartirDeLaBDD(int[] values) throws SQLException // Obtenir tous les éléments de la base de données
    {
        int n = values.length;
        for(int i = 0; i < n;i++)
        {
            this.getPst().setInt(i,values[i]); // a faire pour float et string
        }
        ResultSet table = this.getPst().executeQuery();
        table.last();    
        int size = table.getRow(); 
        table.first();
        ResultSetMetaData metaData = table.getMetaData();
        int nombreDAttributsResultat = metaData.getColumnCount();
        Object [][] resultat = new Object[size][nombreDAttributsResultat];
        int compteur = -1;
        while (table.next())
        {
            compteur += 1;
            for (int param = 1; param <= nombreDAttributsResultat; param++) 
            {
                String type = metaData.getColumnTypeName(param);
                switch (type) 
                {
                    case "INTEGER" :
                        resultat[compteur][param-1] = table.getInt(metaData.getColumnName(param));
                        break;
                    case "FLOAT" :
                        resultat[compteur][param-1] = table.getFloat(metaData.getColumnName(param));
                        break;
                    case "STRING" :
                        resultat[compteur][param-1] = table.getString(metaData.getColumnName(param));
                        break;
                }
                
            }
            System.out.println("Afficher les variables et leurs valeurs ici pour chaque ligne, et le numéro de ligne");
        }
        return resultat;

    }*/

}