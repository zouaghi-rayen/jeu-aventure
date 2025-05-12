package fr.insarouen.iti.prog.aventure.elements;
//imports
import fr.insarouen.iti.prog.aventure.ITIAventureException;

/**
 * Interface Executable, qui permet de gérer un executable, c'est-à-dire une entité qui va intergair et modifier la partie. Utilisé pour les joueurs et c'est tout pour l'instant
*/
public interface Executable {
    /**
     * Methode executer, à implémenter avec ce qu'on veut faire à chaque fois que l'executable exécute 
     * @throws ITIAventureException si quoi que ce soit se passe mal en gros 
     */
    void executer() throws ITIAventureException ;
}