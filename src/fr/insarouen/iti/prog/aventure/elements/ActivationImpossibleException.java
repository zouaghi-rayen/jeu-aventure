/**
 * Exception générale à lever en cas de problème de monde
 */


package fr.insarouen.iti.prog.aventure.elements;
import fr.insarouen.iti.prog.aventure.elements.ActivationException;
/**
 * Classe d'exception en cas de problème d'activation, qui herite de ActivationException
 */

public class ActivationImpossibleException extends ActivationException{
    
    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public ActivationImpossibleException(String message){
        super(message);
    }

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    
    public ActivationImpossibleException(String message, Throwable cause){
        super(message,cause);
    }
}