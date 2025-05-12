package fr.insarouen.iti.prog.aventure;

import java.sql.* ;

import java.io.* ;

import java.util.Arrays;

public class LecteurBaseDeDonnees extends BaseDeDonnees
{
    public LecteurBaseDeDonnees(String url, String utilisateur, String motDePasse) throws SQLException
    {
        super(url,utilisateur,motDePasse);
    }

    public Object[][] lireAPartirDeLaBDD(int[] values) throws SQLException // Obtenir tous les éléments de la base de données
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

    }

    

}