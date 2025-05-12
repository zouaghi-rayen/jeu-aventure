/**
 * Exception générale à lever en cas de problème de vivant
 */

package fr.insarouen.iti.prog.aventure.elements.vivants;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Classe d'exception en cas de problème de vivant, qui herite de ITAventureException
 */

public class VivantException extends ITIAventureException{
    
    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public VivantException(String message){
        super(message);
    }

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    
    public VivantException(String message, Throwable cause){
        super(message,cause);
    }
}
