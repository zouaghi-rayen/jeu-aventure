/**
 * Exception générale à lever en cas de problème de monde
 */


package fr.insarouen.iti.prog.aventure.elements;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Classe d'exception en cas de problème d'activation, qui herite de ITAventureException
 */

public class ActivationException extends ITIAventureException{
    
    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public ActivationException(String message){
        super(message);
    }

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    
    public ActivationException(String message, Throwable cause){
        super(message,cause);
    }
}