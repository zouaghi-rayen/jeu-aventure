/**
 * La classe Piece represente un element structurel du monde du jeu
 * ou des objets et des vivants peuvent se trouver.
 */
package fr.insarouen.iti.prog.aventure.elements.structure ;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;

import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
import java.util.List;
import java.util.Collection;
import java.util.Collections;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;

public class Piece extends ElementStructurel {

    private Map <String,Objet> tabObjets= new HashMap<>();
    private Map <String,Vivant> tabVivants = new HashMap<>();
    private Map<String,Porte> tabPortes = new HashMap<>();

    //Constructeur
    /**
     * Constructeur de la classe Piece.
     * @param nom Le nom de la piece.
     * @param monde Le monde dans lequel la piece existe.
     */
    public Piece (String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException{
        super(nom, monde);
    }

    /**
     * Verifie si un objet est present dans la piece.
     * @param objet L'objet a verifier.
     * @return true si l'objet est present, sinon false.
     */
    public boolean contientObjet(Objet objet){
        return this.contientObjet(objet.getNom());
    }

    /**
     * Verifie si un objet est present dans la piece par son nom.
     * @param nomObjet Le nom de l'objet a verifier.
     * @return true si l'objet est present, sinon false.
     */
    public boolean contientObjet(String nomObjet){
        
        /*boolean estPresent = false;
        int i=0;
        if (this.tabObjets != null){
            while (i < this.tabObjets.length && !estPresent){
                if (nomObjet.equals(this.tabObjets[i].getNom())){
                    estPresent = true;
                }
                i++;
            }
            return estPresent;
        }else{
            return false;
        }
        */
       return this.tabObjets.containsKey(nomObjet);
    }

    /**
     * Depose un objet dans la piece.
     * @param objet L'objet a deposer.
     */
public void deposer(Objet objet) {
    this.tabObjets.put(objet.getNom(), objet);
    /*if (this.tabObjets == null) {
        this.tabObjets = new Objet[]{objet};
    } else {
        Objet[] temp = Arrays.copyOf(this.tabObjets, this.tabObjets.length + 1);
        temp[this.tabObjets.length] = objet; 
        this.tabObjets = temp; 
    }*/
}


    /**
     * Retire un objet de la piece.
     * @param objet L'objet a retirer.
     * @return L'objet retire.
     */
    public Objet retirer(Objet objet) throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException{
        return this.retirer(objet.getNom());
    }

    /**
     * Retire un objet de la piece par son nom.
     * @param nom Le nom de l'objet a retirer.
     * @return L'objet retire, ou null s'il n'est pas present.
     */

public Objet retirer(String nom) throws ObjetAbsentDeLaPieceException, ObjetNonDeplacableException {
    Objet rep = getObjet(nom);
    
    if (rep == null) {
        throw new ObjetAbsentDeLaPieceException(String.format("Objet %s absent de la piece %s",nom,this.getNom()));
    }
    
    if (!rep.estDeplacable()) {
        throw new ObjetNonDeplacableException(String.format("L'objet %s n'est pas déplaçable",nom));
    }
    
    /*Objet[] nvtab = new Objet[this.tabObjets.length - 1];
    int j = 0;

    for (int i = 0; i < this.tabObjets.length; i++) {
        if (!this.tabObjets[i].getNom().equals(nom)) {
            if (j < nvtab.length) {  
                nvtab[j++] = this.tabObjets[i];
            }
        }
    }

    this.tabObjets = nvtab;
    return rep;
    */
    this.tabObjets.remove(nom);
    return rep;

    }


    /**
     * Retourne l'objet correspondant à un nom si il est dans la pièce, null sinon
     * @param nom le nom de l'objet recherché
     * @return Un objet.
     */
    public Objet getObjet(String nom){
        /*for (int i=0; i<this.tabObjets.length ; i++){
            if (nom.equals(this.tabObjets[i].getNom())){
                return this.tabObjets[i];
            }
        }
        return null;*/
        return this.tabObjets.get(nom);
    }

    /**
     * Retourne la liste des objets presents dans la piece.
     * @return Un tableau d'objets.
     */
    public Collection<Objet> getObjets(){
        return Collections.unmodifiableCollection(this.tabObjets.values());
    }


    /**
     * Retourne la liste des vivants presents dans la piece.
     * @return Un tableau de vivants.
     */
    public Collection<Vivant> getVivants(){
        //return this.tabVivants.values().toArray(new Vivant[0]);
        return Collections.unmodifiableCollection(this.tabVivants.values());
    }

    /**
     * Verifie si un vivant est present dans la piece.
     * @param vivant Le vivant a verifier.
     * @return true si le vivant est present, sinon false.
     */
    public boolean contientVivant (Vivant vivant){
        return this.contientVivant(vivant.getNom());
    }

    /**
     * Verifie si un vivant est present dans la piece par son nom.
     * @param nomVivant Le nom du vivant.
     * @return true si le vivant est present, sinon false.
     */
    public boolean contientVivant (String nomVivant){
        /*boolean estPresent = false;
        int i=0;
        if (tabVivants != null){
            while (i < tabVivants.length && !estPresent){
                if (nomVivant.equals(tabVivants[i].getNom())){
                    estPresent = true;
                }
                i++;
            }
            return estPresent;
        }else{
            return false;
        }*/
        return this.tabVivants.containsKey(nomVivant);
    }

    /**
     * Fait entrer un vivant dans la piece.
     * @param vivant Le vivant a faire entrer.
     */
    public void entrer ( Vivant vivant) throws VivantAbsentDeLaPieceException{
        if (!this.contientVivant(vivant)){
            if (vivant.getPiece()!=null){
                try {
                    vivant.getPiece().sortir(vivant);
                }
                catch( VivantAbsentDeLaPieceException ex){
                    throw new Error("Ne devrait pas arriver",ex);
                }
            }
            this.tabVivants.put(vivant.getNom(), vivant);
            vivant.setPiece(this);
        }
    }

    /**
     * Fait sortir un vivant de la piece.
     * @param vivant Le vivant a sortir.
     * @return Le vivant sorti.
     */
    public Vivant sortir (Vivant vivant) throws VivantAbsentDeLaPieceException{
        return this.sortir(vivant.getNom());
    }
    
    /**
     * Fait sortir un vivant de la piece par son nom.
     * @param nom Le nom du vivant.
     * @return Le vivant sorti, ou null s'il n'est pas present.
     */
    public Vivant sortir (String nom) throws VivantAbsentDeLaPieceException{
        Vivant v= this.tabVivants.remove(nom);
        if (v==null){
            throw new VivantAbsentDeLaPieceException(String.format("Le vivant %s n'est pas dans la piece %s",nom,this.getNom()));
        }
        v.setPiece(null);
        return v;
    }   
    /**
     * Ajoute une porte 
     * @param porte la porte à ajouter
     */
    protected void addPorte(Porte porte){
        this.tabPortes.put(porte.getNom(),porte);
    }

    /**
     * Teste si une pièce possède une porte  
     * @param porte la porte qu'on cherche
     */
    public boolean aLaPorte(Porte porte){
        return this.tabPortes.containsValue(porte);
    }

    /**
     * Teste si une pièce possède une porte  
     * @param nom le nom de la porte qu'on cherche
     */
    public boolean aLaPorte(String nom){
        return this.tabPortes.containsKey(nom);
    }

    /**
     * Retourne la liste des portes d'une pièce
     * @return un maping avec des noms et des portes
     */
    public Collection<Porte> getPortes(){
        return Collections.unmodifiableCollection(this.tabPortes.values());
    }

    public Porte getPorte(String nom){
        return this.tabPortes.get(nom);
    }
    /**
     * Retourne une representation textuelle de la piece (Redéfinition de la méthode toString de la super classe Object).
     * @return Une chaine representant la piece et son contenu.
     */
    public String toString(){
        
        StringBuilder resultat = new StringBuilder("Nom de la pièce : ");
        resultat.append(super.getNom());
        resultat.append("\nObjets : ");
        if (!(this.tabObjets == null)){
            Objet[] listeObjets=this.getObjets().toArray(new Objet[0]);
            for (int i=0;i<this.tabObjets.size();i++){
                if (!(listeObjets[i]== null)){
                resultat.append(listeObjets[i].getNom());
                resultat.append("\n");
                }
            }
        } 

        if (!(tabVivants == null)){
            resultat.append("\nVivants : ");

            Vivant [] listeVivants=this.getVivants().toArray(new Vivant[0]);
            for (int i=0;i<this.tabVivants.size();i++){
                resultat.append(listeVivants[i].getNom());
                resultat.append("\n");
            }
        }
        
        return resultat.toString();
    }
}
