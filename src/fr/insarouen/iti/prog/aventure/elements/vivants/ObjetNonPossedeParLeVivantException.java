/**
 * Exception à lever si un vivant essaie d'utiliser un objet qu'il ne possède pas 
 */

package fr.insarouen.iti.prog.aventure.elements.vivants;

/**
 * Classe d'exception en cas d'objet non possédé par le vivant, qui hérite de VivantException
 */

public class ObjetNonPossedeParLeVivantException extends VivantException{
    
    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public ObjetNonPossedeParLeVivantException(String message) {
        super(message);
    }

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    
    public ObjetNonPossedeParLeVivantException(String message, Throwable cause){
        super(message,cause);
    }
}
