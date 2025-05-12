/**
 * Exception générale à lever en cas de problème d'élément structurel
 */


package fr.insarouen.iti.prog.aventure.elements.structure;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Classe d'exception en cas de problème d'élément structurel, qui herite de ITAventureException
 */

public class ElementStructurelException extends ITIAventureException{
    

    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public ElementStructurelException(String message){
        super(message);
    }
    
    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */

    public ElementStructurelException(String message,Throwable cause){
        super(message,cause);
    }
}