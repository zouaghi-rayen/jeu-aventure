package fr.insarouen.iti.prog.aventure.data;
//les imports
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import java.util.Collection;

/**
 * Interface Enregistreur, qui permet de sauvegarder une partie
 */
public interface Enregistreur {
    /**
     * Méthode enregistrer qui permet de sauvegarder la partie à partir de paramètres
     * @param monde Le monde que l'on souhaite sauvegarder
     * @param conditions Les conditions de fin de ce monde, car c'est le seul élément dont on a besoin et qui n'est pas stocké dans le monde
     * @throws Throwable throwable :)
     */
    void enregistrer(Monde monde, Collection<ConditionDeFin> conditions) throws Throwable;
}