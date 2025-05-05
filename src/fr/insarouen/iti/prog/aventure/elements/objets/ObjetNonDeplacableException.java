/**
 * Exception à lever si on essaie de déplacer un objet qui n'est pas déplaçable.
 */

package fr.insarouen.iti.prog.aventure.elements.objets;

/**
 * Classe d'exception en cas d'objet non déplaçable, qui hérite de ObjetException
 */
public class ObjetNonDeplacableException extends ObjetException{
   
   
    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public ObjetNonDeplacableException (String message){
        super(message);
    }

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    
    public ObjetNonDeplacableException (String message, Throwable cause){
        super(message,cause);
    }
}
