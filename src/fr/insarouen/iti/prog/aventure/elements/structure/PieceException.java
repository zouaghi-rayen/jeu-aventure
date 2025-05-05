/**
 * Exception générale à lever en cas de problème de pièce
 */


package fr.insarouen.iti.prog.aventure.elements.structure;
import fr.insarouen.iti.prog.aventure.ITIAventureException;


/**
 * Classe d'exception en cas de problème de pièce, qui herite de ITAventureException
 */

public class PieceException extends ElementStructurelException{
    
    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public PieceException(String message){
        super(message);
    }

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    
    public PieceException(String message,Throwable cause){
        super(message,cause);
    }
}