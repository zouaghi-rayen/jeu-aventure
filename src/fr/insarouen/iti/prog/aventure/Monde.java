/**
 * Classe representant un Monde dans lequel evoluent des entites.
 */

package fr.insarouen.iti.prog.aventure;

import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
import java.lang.StringBuilder;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import java.util.Collection;
import java.util.Collections;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * Classe representant un Monde contenant des entites.
 */

public class Monde {
    private String nom;
    private Map<String,Entite> tabEntite;

    //Constructeurs
    /**
     * Constructeur de la classe Monde.
     * 
     * @param nom Le nom du monde.
     */

    public Monde(String nom){
        this.nom = nom; 
        this.tabEntite = new HashMap<>(); 
    }

    //Méthodes


    /**
     * Retourne le nom du monde.
     * 
     * @return Le nom du monde.
     */

    public String getNom(){
        return this.nom;
    }

    /**
     * Retourne une entite du monde en fonction de son nom.
     * 
     * @param nom Le nom de l'entite.
     * @return L'entite correspondante, ou null si elle n'est pas trouvee.
     */

    public Entite  getEntite(String nom){
        /*for (int i=0; i<tabEntite.length ; i++){
            if (nom.equals(tabEntite[i].getNom())){
                return tabEntite[i];
            }
        }
        return null;
        */
       return this.tabEntite.get(nom);
    }

    /**
     * Retourne la liste des entites presentes dans le monde.
     * 
     * @return Un tableau contenant toutes les entites du monde.
     */

    public Collection<Entite> getEntites(){
        /*return this.tabEntite.values().toArray(new Entite[0]);*/
        return Collections.unmodifiableCollection(this.tabEntite.values());
    }
    
    /**
     * Ajoute une entite au monde.
     * Vérifie d'abord les deux cas d'exception : 
     * - si le nom de l'entité n'est pas déjà utilisé par une autre entité dans le même monde 
     * - si l'entité elle même n'est pas déjà dans un autre monde 
     * 
     * @param entite L'entite a ajouter.
     */

    public void ajouter (Entite entite) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException{
        //Version sans arrays.copyof
        /* 
        int longueur=this.tabEntite.length;
		Entite[] tabEntites = new Entite[longueur+1];
        tabEntites[0]=entite;
        
		for (int i=0;i<longueur;i++){
			tabEntites[i]=this.tabEntite[i];
		}
		tabEntites[longueur]=entite;
        */
        //Une meilleur version :)
        if (this.getEntite(entite.getNom())!=null){
            throw new NomDEntiteDejaUtiliseDansLeMondeException(String.format("L'entité %s est deja utilisée dans le monde %s ",entite.getNom(),this.tabEntite));
        }

        if (entite.getMonde() != this){
            throw new EntiteDejaDansUnAutreMondeException(String.format("L'entite %s existe deja dans un autre monde",entite.getNom()));
        }

        /*Entite [] tabEntites = Arrays.copyOf(this.tabEntite , this.tabEntite.length + 1); 
        //crée une copie du tableau qu'on donne comme premier paramètre, on choisit la taille du tableau copié avec le deuxième paramètre
        tabEntites[this.tabEntite.length]=entite;
	    this.tabEntite=tabEntites;*/
        this.tabEntite.put(entite.getNom(),entite);
	}

    /** 
     * Retourne une representation textuelle du monde et de ses entites (Redéfinition de la méthode toString de la super classe Oject).
     * 
     * @return Une chaine de caracteres representant le monde.
     */

    public String genererNom(String prefixe){
        int nbre_alea=(int)(100*Math.random());
        String new_name=prefixe+nbre_alea;
        while (this.getEntite(new_name)!=null){
            nbre_alea=(int)(100*Math.random());
            new_name=prefixe+nbre_alea;
        }
        return new_name;
    }

    public String toString(){
        
        StringBuilder resultat = new StringBuilder("Nom du Monde : ");
        resultat.append(this.getNom());
        resultat.append("\nEntites :");
        Entite [] listeEntites = this.tabEntite.values().toArray(new Entite[0]);
		for (int i=0;i<this.tabEntite.size();i++){
			resultat.append(listeEntites[i].getNom());
            resultat.append("\n");
		}
        return resultat.toString();
    }

}