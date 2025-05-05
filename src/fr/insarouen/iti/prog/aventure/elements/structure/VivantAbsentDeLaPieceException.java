/**
 * Exception à lever si on essaie d'interagir avec un vivant qui n'est pas dans la pièce dans laquelle on se trouve 
 */


package fr.insarouen.iti.prog.aventure.elements.structure;

/**
 * Classe d'exception en cas de vivant absent de la pièce, qui hérite de PièceException
 */

public class VivantAbsentDeLaPieceException extends PieceException{
    
    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public VivantAbsentDeLaPieceException(String message){
        super(message);
    }

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    
    public VivantAbsentDeLaPieceException(String message, Throwable cause){
        super(message,cause);
    }
}