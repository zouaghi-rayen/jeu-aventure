package fr.insarouen.iti.prog.aventure.elements.vivants;

//imports
import fr.insarouen.iti.prog.aventure.ITIAventureException;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.elements.ActivationException;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteFermeException;
import fr.insarouen.iti.prog.aventure.elements.structure.PorteInexistanteDansLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.Etat;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;
import java.util.Collection;


/**
 * Classe représentant un joueur humain
 */

public class JoueurHumain extends Vivant {
    /**l'ordre que doit executer le joueur */
    private String ordre;
    //Constructeur
     /**
     * Constructeur de la classe JoueurHumain. Récupère certaines infos de la classe Vivant dont il extends
     * @param nom Le nom du joueur.
     * @param monde Le monde dans lequel il est
     * @param pointsVie Les points de vie.
     * @param pointsForce Les points de force.
     * @param piece La piece actuelle du joueur.
     * @param objets Les objets possedes par le joueur.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException si on essaie de créer une entié avec un nom déjà pris
     */
    public JoueurHumain(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece, Objet... objets) throws NomDEntiteDejaUtiliseDansLeMondeException {
	super(nom, monde, pointsVie, pointsForce, piece, objets);
    }

    //Methodes 
    /** 
     * Permet d'accéder en lecture à l'ordre assigné au vivant
     * @return L'ordre que le joueur doit réaliser
     */
    public String getOrdre() {
	return this.ordre;
    }

    /** 
     * Permet d'accéder en écriture à l'ordre assigné au vivant
     * @param ordre L'ordre que le joueur doit réaliser
     */
    public void setOrdre(String ordre) {
	this.ordre = ordre;
    }
    
    /**
     * Methode qui permet au joueur de prendre un objet
     * @param nomObjet le nom de l'objet à prendre 
     * @throws ObjetNonDeplacableException si le joueur essaie de prendre un objet non déplaçable
     * @throws ObjetAbsentDeLaPieceException si le joueur essaie de prendre un objet qui n'est pas dans la pièce où il se trouve
     */
    private void commandePrendre(String nomObjet) throws ObjetNonDeplacableException, ObjetAbsentDeLaPieceException {
	this.prendre(nomObjet);
    }

    /**
     * Methode qui permet au joueur de poser un objet
     * @param nomObjet le nom de l'objet à poser 
     * @throws ObjetNonPossedeParLeVivantException si le joueur essaie de poser un objet qu'il ne possede pas
     */
    private void commandePoser(String nomObjet) throws ObjetNonPossedeParLeVivantException {
	this.deposer(nomObjet);
    }

    /**
     * Methode qui permet au joueur de franchir une porte
     * @param nomPorte le nom de la porte à franchir 
     * @throws PorteFermeeExcpetion si le joueur essaie de franchir une porte fermee
     * @throws PorteInexistanteDansLaPieceException si le joueur essaie de franchir une porte qui n'est pas dans la pièce où il se trouve
     */
    private void commandeFranchir(String nomPorte) throws PorteFermeException, PorteInexistanteDansLaPieceException {
	this.franchir(nomPorte);
    }

    /**
     * Methode qui permet au joueur d'ouvrir une porte
     * @param nomPorte le nom de la porte à ouvrir
     * @throws ActivationException si le joueur essaie d'ouvir une porte et qu'il y a un problème
     * @throws PorteInexistanteDansLaPieceException si le joueur essaie d'ouvir une porte qui n'est pas dans la pièce où il se trouve
     */
    private void commandeOuvrirPorte(String nomPorte) throws ActivationException, PorteInexistanteDansLaPieceException {
	if (!this.getPiece().aLaPorte(nomPorte))
	    throw new PorteInexistanteDansLaPieceException(String.format("%s ne possède pas %s", this.getPiece().getNom(), nomPorte));
	this.getPiece().getPorte(nomPorte).activer();
    }

    /**
     * Methode qui permet au joueur d'ouvrir une porte avec un objet
     * @param nomPorte le nom de la porte à ouvrir
     * @param nomObjet le nom de l'objet avec lequel on ouvre la porte
     * @throws ActivationException si le joueur essaie d'ouvir une porte et qu'il y a un problème
     * @throws PorteInexistanteDansLaPieceException si le joueur essaie d'ouvir une porte qui n'est pas dans la pièce où il se trouve
     * @throws ObjetNonPossedeParLeVivantException si le joueur essaie d'ouvir une porte avec un objet qu'il ne possède pas
     */
    private void commandeOuvrirPorte(String nomPorte, String nomObjet) throws ActivationException, PorteInexistanteDansLaPieceException, ObjetNonPossedeParLeVivantException {
	if (!this.possede(nomObjet))
	    throw new ObjetNonPossedeParLeVivantException(String.format("%s ne possède pas %s", this.getNom(), nomObjet));
	if (!this.getPiece().aLaPorte(nomPorte))
	    throw new PorteInexistanteDansLaPieceException(String.format("%s ne possède pas %s", this.getPiece().getNom(), nomPorte));
	this.getPiece().getPorte(nomPorte).activerAvec(this.getObjet(nomObjet));
    }

    /**
     * Methode qui permet d'obtenir une méthode à partir de son nom
     * @param commande Le nom de la commande à éxecuter
     * @return La méthode correspondante
     * @param args la liste des paramètres avec lesquels on veut appeler la méthode
     * @throws NoSuchMethodException si le nom de la méthode n'est pas reconnu
     */
    private Method getMethod(String commande, List<String> args) throws NoSuchMethodException{
        Class<?>[] argTypes = new Class<?>[args.size()];
        Arrays.fill(argTypes, String.class);
        return this.getClass().getDeclaredMethod(String.format("commande%s", commande), argTypes);
    }

    /**
     * Methode qui permet au joueur d'executer la commande qu'il souhaite
     * @throws ITIAventureException si il y a un problème quelconque
     */
    @Override
    public void executer()  throws ITIAventureException  {
        Scanner stdin = new Scanner(this.ordre);

        String commande = stdin.next();
        List<String> args = new ArrayList<String>();
        while(stdin.hasNext()){
            args.add(stdin.next());
        }

        try{
            Method methode = this.getMethod(commande, args);
            methode.invoke(this, args.toArray());
        } catch(InvocationTargetException e1) {
            throw (ITIAventureException)e1.getTargetException();
        } catch(Exception e) {
            throw new CommandeImpossiblePourLeVivantException(String.format("La commande %s ne peut pas être utilisée", commande));
        } finally {
            stdin.close();
        }
    }


    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Joueur ");
        sb.append(this.getNom());
        sb.append(" dans ");
        sb.append(this.getPiece().getNom());
        sb.append(String.format("\nLes objets de la piece sont %s: ",this.getPiece().getObjets()));
        sb.append(String.format("\nLes objets que le joueur %s possède sont %s : ",this.getNom(),this.getObjets()));
        Collection<Objet> objetsPiece = this.getPiece().getObjets();
        if (objetsPiece.size() > 0) {
            sb.append(" contenant ");
            for (Objet objet : objetsPiece) {
                sb.append(objet.getNom());
                sb.append(", ");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.deleteCharAt(sb.length() - 1);
        }

        Collection<Porte> portes = this.getPiece().getPortes();
        if (portes.size() > 0) {
            sb.append(" avec les portes ");
            for (Porte porte : portes) {
                sb.append(porte.getNom());
                Etat etat = porte.getEtat();
                sb.append("[");
                sb.append(etat);
                sb.append("]");
                sb.append(", ");
            }
            sb.deleteCharAt(sb.length() - 1);
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }
}
