/**
 * Exception à lever si on essaie d'ajouter une entité 
 * à un monde alors qu'elle est déjà dans un autre, 
 * car on a décidé qu'une même entité ne pouvait pas être 
 * dans deux mondes différents
 */

package fr.insarouen.iti.prog.aventure;

/**
 * Classe d'exception en cas d'entité déjà dans un autre monde, qui hérite de MondeException
 */

public class EntiteDejaDansUnAutreMondeException extends MondeException {
    
    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public EntiteDejaDansUnAutreMondeException(String message){
        super(message);
    }

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    
    public EntiteDejaDansUnAutreMondeException(String message, Throwable cause){
        super(message,cause);
    }
}
