package fr.insarouen.iti.prog.aventure.data;
// les imports
import java.io.ObjectOutputStream;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;

//Les exceptions
import java.io.IOException;
import java.util.Collection;

/**
 * Classe enregistreur serialisation, qui implemente l'interface enregistreur et qui permet d'enregistrer une partie par serialisation 
 */
public class EnregistreurSerialisation implements Enregistreur{
    /** l'oos cible des infos */
    private ObjectOutputStream oos;
    //Constructeur
    /**
     * Constructeur de la classe EnregistreurSerialisation .
     * @throws IOException levée lors de problème d'entrée sortie
     * @param oos L'ObjectOutputStream qui contient les informations à enregistrer
     */
    public EnregistreurSerialisation(ObjectOutputStream oos) throws IOException{
        this.oos=oos;
    }

    //Méthode

    /**
     * Méthode enregistrer qui permet de sauvegarder la partie à partir de paramètres
     * @param monde Le monde que l'on souhaite sauvegarder
     * @param conditionsDeFin Les conditions de fin de ce monde, car c'est le seul élément dont on a besoin et qui n'est pas stocké dans le monde
     * @throws IOException levée lors de problème d'entrée sortie
     */
    @Override
    public void enregistrer(Monde monde, Collection<ConditionDeFin> conditionsDeFin ) throws IOException{
        this.oos.writeObject(monde);
        this.oos.writeObject(conditionsDeFin);
    }
}