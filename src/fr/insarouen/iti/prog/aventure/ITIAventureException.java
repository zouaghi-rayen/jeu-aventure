/**
 * Classe exception générale de laquelle hérite chaque exception du jeu 
 */

package fr.insarouen.iti.prog.aventure;
import java.lang.Exception;

/**
 * Classe d'exception utilisée pour toutes les exceptions du jeu
 */

public class ITIAventureException extends Exception{
    
    //Méthodes

    /**
     * Récupère le message d'exception
     * 
     * @param message Le message d'exception à lever
     */

    public ITIAventureException(String message){
        super(message);
    }

    /**
     * Récupère le message d'exception, aini qu'une potentielle cause
     * 
     * @param message Le message d'exception à lever
     * @param cause La potentielle cause de l'exception
     */
    
    public ITIAventureException(String message, Throwable cause){
        super(message,cause);
    }
}
