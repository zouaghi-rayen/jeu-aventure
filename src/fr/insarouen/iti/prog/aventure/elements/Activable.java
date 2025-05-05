package fr.insarouen.iti.prog.aventure.elements;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.ActivationException;

public interface Activable {
    void activer() throws ActivationException;
    void activerAvec(Objet objet) throws ActivationException;
    boolean activableAvec(Objet objet);   
}