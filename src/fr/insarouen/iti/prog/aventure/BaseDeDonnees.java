package fr.insarouen.iti.prog.aventure;
import java.sql.* ;
import java.io.* ;
import java.util.Arrays;

public class BaseDeDonnees 
{
    String url;
    String utilisateur;
    String motDePasse;
    Connection connexion;
    PreparedStatement pst;

    public void BaseDeDonnees(String url, String utilisateur, String motDePasse) throws SQLException // Initialiser la connextion à la BDD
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

    public void insererElement(Object element) // Ajouter un élément dans la base de données
    {
        
    }

    public Object[][] executeQuery(int[] values) throws SQLException // Obtenir tous les éléments de la base de données
    {
        int n = values.length;
        for(int i = 0; i < n;i++)
        {
            this.pst.setInt(i,values[i]); // a faire pour float et string
        }
        ResultSet table = this.pst.executeQuery();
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

    }

    public void closeBaseDeDonnees() throws SQLException // Fermer la connexion à la BDD
    {
        this.pst.close();
        this.connexion.close();
    }



}

