/**
 * Exception à lever si on essaie d'interagir avec un objet qui n'est pas dans la pièce dans laquelle on se trouve 
 */

package fr.insarouen.iti.prog.aventure.elements.structure;

/**
 * Classe d'exception en cas d'objet absent de la pièce, qui hérite de PieceException
 */

public class ObjetAbsentDeLaPieceException extends PieceException{
    
    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public ObjetAbsentDeLaPieceException(String message){
        super(message);
    }

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    
    public ObjetAbsentDeLaPieceException(String message, Throwable cause){
        super(message,cause);
    }
}