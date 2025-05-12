/**
 * Exception générale à lever en cas de commande non disponible pour le vivant
 */

package fr.insarouen.iti.prog.aventure.elements.vivants;
import fr.insarouen.iti.prog.aventure.elements.vivants.VivantException;

/**
 * Classe d'exception en cas de problème de vivant, qui herite de ITAventureException
 */

public class CommandeImpossiblePourLeVivantException extends VivantException{
    
    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public CommandeImpossiblePourLeVivantException(String message){
        super(message);
    }

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    
    public CommandeImpossiblePourLeVivantException(String message, Throwable cause){
        super(message,cause);
    }
}
