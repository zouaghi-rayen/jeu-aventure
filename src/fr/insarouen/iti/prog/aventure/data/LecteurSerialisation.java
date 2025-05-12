package fr.insarouen.iti.prog.aventure.data;
// les imports
import java.io.ObjectInputStream;
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;

//Les exceptions
import java.io.IOException;
import java.lang.ClassNotFoundException;
import java.util.Collection;

/**
 * Classe LecteurSerialisation, qui implemente l'interface Lecteur et qui permet de lire le fichier de sauvegarde d'une partie et de la reconstituer
 */
public class LecteurSerialisation implements Lecteur {
    /**l'ois source */
    private ObjectInputStream ois;
    /**le monde qu'on veut recréer */
    private Monde monde;
    /**Les conditions de fin de cette partie  */
    private Collection<ConditionDeFin> conditions;

    //Constructeur
    /**
     * Constructeur de la classe LecteurSerialisation .
     * @throws IOException erreur d'input output
     * @throws ClassNotFoundException classe non trouvée
     * @param ois L'ObjectInputStream qui contient les informations enregistrées
     */
    @SuppressWarnings("unchecked")
    public LecteurSerialisation(ObjectInputStream ois)throws IOException, ClassNotFoundException{
        this.monde = (Monde)ois.readObject();
        this.conditions = (Collection<ConditionDeFin>)ois.readObject();

    }

    /**
     * Méthode qui permet d'obtenr le monde de la partie créée
     * @return Le monde créé par la lecture de la sauvegarde
     */
    public Monde getMonde() {
        return this.monde;
    }

    /**
     * Méthode qui permet d'obtenr les conditions de fin de la partie créée
     * @return les conditions de fin données par la lecture de la sauvegarde
     */
    public Collection<ConditionDeFin> getConditionsDeFin(){
        return this.conditions;
    }
}