/**
 * La classe Vivant represente une entite qui possede des points de vie (PV) et des points de force (PF),
 * peut se deplacer entre les pieces et manipuler des objets.
 */
package fr.insarouen.iti.prog.aventure.elements.vivants;
//imports
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.Etat;

import java.util.Arrays;
import java.util.Map;
import java.util.HashMap;
import java.util.Collection;
import java.util.Collections;

import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteFermeException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteInexistanteDansLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.vivants.ObjetNonPossedeParLeVivantException;
import fr.insarouen.iti.prog.aventure.elements.structure.VivantAbsentDeLaPieceException;


public  class Vivant extends Entite {
    //Constructeur
    private int PV;
    private int PF;
    private Piece piece;
    private Map<String,Objet> tabObjets = new HashMap<>();
     /**
     * Constructeur de la classe Vivant.
     * @param nom Le nom du vivant.
     * @param monde Le monde dans lequel il existe.
     * @param PV Les points de vie.
     * @param PF Les points de force.
     * @param piece La piece actuelle du vivant.
     * @param objets Les objets possedes par le vivant.
     */
    public Vivant(String nom, Monde monde, int PV, int PF, Piece piece, Objet ... objets ) throws VivantAbsentDeLaPieceException,NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException{
        super(nom, monde);
        this.PV = PV; 
        this.PF = PF;
        for (Objet o : objets){
            this.tabObjets.put(o.getNom(),o);
        }
        if (piece!=null){
            piece.entrer(this);
        }
    }

    /**
     * Permet d'accéder en lecture au nombre de PV d'un vivant
     * @return le nombre de PV du vivant
     */
    public int getPV(){
        return this.PV;
    }

    /**
     * Permet d'accéder en écriture au nombre de PV d'un vivant
     * @param i le futur nombre de PV du vivant
     */
    public void setPV(int i){
        this.PV = i;
    }


    /**
     * Permet au vivant de prendre un objet dans sa piece.
     * @param objet L'objet a prendre.
     */
    public void prendre(Objet objet) throws ObjetAbsentDeLaPieceException,ObjetNonDeplacableException{
        this.prendre(objet.getNom());
    }


    /**
     * Permet au vivant de prendre un objet par son nom.
     * @param nom Le nom de l'objet a prendre.
     */
    public void prendre(String nom) throws ObjetAbsentDeLaPieceException,ObjetNonDeplacableException{
        this.tabObjets.put(nom,this.piece.retirer(nom));
    }

     /**
     * Permet au vivant de deposer un objet dans sa piece.
     * @param nom Le nom de l'objet a deposer.
     */
    public void deposer(String nom) throws ObjetNonPossedeParLeVivantException{
        
        if (!this.possede(nom)){
            throw new ObjetNonPossedeParLeVivantException(String.format("Objet %s non posede par le vivant %s",nom,this.getNom()));
        }
        else{
            this.piece.deposer(this.getObjet(nom));
            /*Objet [] nvtab = new Objet[this.tabObjets.length-1]; 
            int j = 0;
            for (int i=0; i < this.tabObjets.length ; i++ ){
                if (!nom.equals(this.tabObjets[i].getNom())){
                    nvtab[j] = this.tabObjets[i];
                    j++;
                }
            } 
            this.tabObjets = nvtab;*/
            this.tabObjets.remove(nom);
        }
    }

    /**
     * Permet au vivant de deposer un objet dans sa piece.
     * @param objet L'objet a deposer.
     */
    public void deposer(Objet objet) throws ObjetNonPossedeParLeVivantException{
        this.deposer(objet.getNom());
    }
    
    /**
     * Retourne la liste des objets possedes par le vivant.
     * @return Un tableau d'objets.
     */

    public Collection<Objet> getObjets(){
        //return this.tabObjets.values().toArray(new Objet[0]);
        return Collections.unmodifiableCollection(this.tabObjets.values());
    }


    /**
     * Retourne un objet possede par le vivant en fonction de son nom.
     * @param nomObjet Le nom de l'objet recherche.
     * @return L'objet correspondant ou null s'il n'est pas trouve.
     */
    public Objet getObjet(String nomObjet){
        //System.out.println("-----------------------------------------je cherche"+nomObjet+" et jai ");
        
        /*for (int i=0; i < this.tabObjets.length ; i++ ){
            //System.out.println(this.getObjets()[i]);
            if (this.tabObjets[i] != null && nomObjet.equals(this.tabObjets[i].getNom())){
                //System.out.println("jai trouve");
                return this.tabObjets[i];   
            }
        
        } 

        //System.out.println("jai pas trouve");

        return null;*/
        return this.tabObjets.get(nomObjet);
    }
    
    /**
     * Verifie si le vivant possede un objet.
     * @param objet L'objet a verifier.
     * @return true si le vivant possede l'objet, sinon false.
     */
    public boolean possede(Objet objet){
        return this.possede(objet.getNom());
    }

    /**
     * Verifie si le vivant possede un objet.
     * @param nom Le nom de l'objet a verifier.
     * @return true si le vivant possede l'objet, sinon false.
     */
    public boolean possede(String nom){
        return this.getObjet(nom) != null;
    }

    public Piece getPiece(){
        return this.piece;
    }
    
    public void setPiece(Piece piece) throws VivantAbsentDeLaPieceException{
        if (piece!=null){
            piece.entrer(this);
        }
        else {
            Piece pieceCourante=this.piece;
            if (pieceCourante!=null && pieceCourante.contientVivant(this)){
            try {
                pieceCourante.sortir(this);
            } 
            catch (VivantAbsentDeLaPieceException ex){
                throw new Error("Ne devrait pas arriver",ex);
            }
          }
        }
        this.piece=piece;
    }

    public void franchir(Porte porte) throws VivantAbsentDeLaPieceException,PorteFermeException,PorteInexistanteDansLaPieceException{
        if (!(this.getPiece().aLaPorte(porte))){
            throw new PorteInexistanteDansLaPieceException(String.format("La porte %s n'existe pas dans la pièce %s",porte.getNom(),this.getPiece().getNom()));
        }
        if (porte.getEtat().equals(Etat.FERME)){
            throw new PorteFermeException(String.format("La porte  %s est fermée",porte.getNom()));
        }
        Piece PieceAFranchir = porte.getPieceAutreCote(this.getPiece());
        PieceAFranchir.entrer(this);
    }

    public void franchir(String nom) throws VivantAbsentDeLaPieceException,PorteFermeException,PorteInexistanteDansLaPieceException{
        this.franchir(this.getPiece().getPorte(nom));
    }
    
    /**
     * Retourne une representation textuelle du vivant (Redéfinition de la méthode toString de la super classe Object).
     * @return Une chaine de caracteres representant le vivant et ses objets.
     */
    public String toString(){
        
        StringBuilder resultat = new StringBuilder("Nom du joueur : ");
        resultat.append(this.getNom());
        resultat.append("\nPièce : "); 
        resultat.append(this.piece.getNom());
        resultat.append("\nObjets : ");
        Objet[] listeObjets=this.tabObjets.values().toArray(new Objet[0]);
		for (int i=0;i<this.tabObjets.size();i++){
            System.out.println(listeObjets[i]);
			resultat.append(listeObjets[i].getNom());
            resultat.append("\n");
		}
        return resultat.toString();
    }
}
    

