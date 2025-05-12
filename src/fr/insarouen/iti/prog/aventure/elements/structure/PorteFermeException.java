package fr.insarouen.iti.prog.aventure.elements.structure;

/**
 * Classe d'exception à lever si un vivant essaie de franchir une porte qui est fermée
 */
public class PorteFermeException extends ElementStructurelException{

    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */
    public PorteFermeException(String message){
        super(message);
    }
    
    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    public PorteFermeException(String message, Throwable cause){
        super(message,cause);
    }
}