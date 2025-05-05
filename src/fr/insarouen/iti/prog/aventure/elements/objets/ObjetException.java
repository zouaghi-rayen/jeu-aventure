/**
 * Exception générale à lever en cas de problème d'objet
 */

package fr.insarouen.iti.prog.aventure.elements.objets;
import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Classe d'exception en cas de problème d'objet, qui herite de ITAventureException
 */

public class ObjetException extends ITIAventureException{


    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public ObjetException(String message){
        super(message);
    }

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    
    public ObjetException(String message, Throwable cause){
        super(message,cause);
    }
}
