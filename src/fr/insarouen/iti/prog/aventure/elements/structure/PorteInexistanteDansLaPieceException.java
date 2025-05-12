package fr.insarouen.iti.prog.aventure.elements.structure;

/**
 * Classe d'exception en cas d'interaction avec une porte inexistante dans la pièce, qui hérite de PièceException
 */

public class PorteInexistanteDansLaPieceException extends PieceException{
    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */
    public PorteInexistanteDansLaPieceException(String message){
        super(message);
    }

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    public PorteInexistanteDansLaPieceException(String message, Throwable cause){
        super(message,cause);
    }
}