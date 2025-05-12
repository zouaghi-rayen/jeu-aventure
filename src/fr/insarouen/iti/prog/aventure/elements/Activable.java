package fr.insarouen.iti.prog.aventure.elements;
//imports
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;

/**
 * Interface Activable, qui permet de gérer un objet activable, c'est-à-dire portes, clés, ...
 */
public interface Activable {
    /**
     * Methode permettant d'activer l'objet 
     * @throws ActivationException si cela lève une exception d'activation
     */
    void activer() throws ActivationException;

    /**
     * Methode permettant d'activer l'objet avec un autre objet
     * @throws ActivationException si cela lève une exception d'activation
     * @param objet l'objet avec lequel on veut activer
     */
    void activerAvec(Objet objet) throws ActivationException;

    /**
     * Methode permettant de savoir si l'objet est activable ou non avec un autre objet
     * @param objet L'objet avec lequel on veut activer notre activable 
     * @return si c'est activabel avec ou non 
     */
    boolean activableAvec(Objet objet);   
}