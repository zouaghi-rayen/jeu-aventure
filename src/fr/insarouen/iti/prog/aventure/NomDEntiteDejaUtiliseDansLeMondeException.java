/**
 * Exception à lever si on essaie de créer une entité dans un monde en 
 * lui donnant un nom qui est déjà utilisé par une autre entité 
 * dans ce monde
 */


package fr.insarouen.iti.prog.aventure;

/**
 * Classe d'exception en cas de nom d'entité déjà utilisé dans le monde, qui hérite de MondeException
 */

public class NomDEntiteDejaUtiliseDansLeMondeException extends MondeException {
    
    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public NomDEntiteDejaUtiliseDansLeMondeException(String message){
        super(message);
    }  

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
      
    public NomDEntiteDejaUtiliseDansLeMondeException(String message,Throwable cause){
        super(message,cause);
    }
}