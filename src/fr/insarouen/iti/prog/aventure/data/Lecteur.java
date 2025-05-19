package fr.insarouen.iti.prog.aventure.data;

//les imports
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import java.util.Collection;

/**
 * Interface Lecteur, qui permet de lire une sauvegarde de partie ou un ficheir de description d'un monde
 */
public interface Lecteur {
    /**
     * Methode getMonde qui permet de lire le monde 
     * @return Le monde qui est lu dans le fichier sauvegarde ou description
     */
    Monde getMonde() throws Exception;

    /**
     * Methpde qui permet de lire les conditions de fin 
     * @return Une collection de condition(s) de fin, lue(s) elles aussi dans le fichier sauvegarde ou description
     */
    Collection<ConditionDeFin> getConditionsDeFin();
}