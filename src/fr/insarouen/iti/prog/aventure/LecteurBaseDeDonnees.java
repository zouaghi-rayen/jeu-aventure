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


    public ArrayList<Object> lireObjets(String nomDeLaTable) throws SQLException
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
                    
                
                case "PIECE":
                    nom = table.getString("nom");
                    nom_monde = table.getString("nom_monde");
                    Piece piece = new Piece(nom,this.monde);
                    resultat.add(piece);

                case "PORTE":
                    nom = table.getString("nom");
                    Etat etat = (Etat)table.getString("etat");
                    nom_monde = table.getString("nom_monde");
                    Porte porte = new Porte(nom,etat,nom_monde);
                    resultat.add(porte);

                case "JOUEURHUMAIN":
                    nom = table.getString("nom");
                    int pointsVie = table.getInt("pointsdevie");
                    int pointsForce = table.getInt("pointsdeforce");
                    nom_piece = table.getString("nom_piece");
                    nom_monde = table.getString("nom_monde");
                    JoueurHumain joueur = new JoueurHumain(nom,monde,pointsVie,pointsForce,nom_piece);
                    resultat.add(joueur);
                
                case "PIED_DE_BICHE":
                    nom = table.getString("nom");
                    String estDeplacable = table.getString("estDeplacable");
                    nom_piece = table.getString("nom_piece"); 
                    PiedDeBiche pdb = new PiedDeBiche(nom, this.monde);
                    resultat.add(pdb);
                
            }
        }
        return resultat;
    }

    public Monde getMonde() throws SQLException
    {   
        Monde monde = (Monde)(lireObjets("MONDE").get(0));
        this.monde = monde;


        ArrayList<Object> piecesObj = lireObjets("PIECE");
        for (Object piece : piecesObj){
            monde.ajouter((Piece)piece);

        }

        ArrayList<Object> portesObj = lireObjets("PORTE");
        for (Object porte : piecesObj){
            monde.ajouter((Porte)porte);
        }

        ArrayList<Object> joueursObj = lireObjets("JOUEURHUMAIN");
        for (Object joueur : joueursObj){
            monde.ajouter((JoueurHumain)joueur);
        }

        ArrayList<Object> pdbObj = lireObjets("PIED_DE_BICHE");
        for (Object pdb : pdbObj){
            monde.ajouter((PiedDeBiche)pdb);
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