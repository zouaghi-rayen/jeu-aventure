/**
 * Exception générale à lever en cas de problème de monde
 */


package fr.insarouen.iti.prog.aventure;

/**
 * Classe d'exception en cas de problème de monde, qui herite de ITAventureException
 */

public class MondeException extends ITIAventureException{
    
    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public MondeException(String message){
        super(message);
    }

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    
    public MondeException(String message, Throwable cause){
        super(message,cause);
    }
}