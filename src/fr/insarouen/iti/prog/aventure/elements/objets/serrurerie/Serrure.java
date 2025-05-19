package fr.insarouen.iti.prog.aventure.elements.objets.serrurerie;

// les imports
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;

//exceptions
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleAvecObjetException;

/**
 * Classe representant une serrure qui herite d'Objet.
 */
public class Serrure extends Objet{
    /**Le nom de la clé associée */
    protected String nom_cle;
    /** l'etat de la serrure */
    private Etat etat=Etat.VERROUILLE;

    //Constructeur
    /**
     * Constructeur de la classe Serrure sans nom
     * @param monde Le monde dans lequel est la serure
     * @throws NomDEntiteDejaUtiliseDansLeMondeException nom déjà utilisé 
     */

    public Serrure(Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(monde.genererNom("Serrure"),monde);
    }

    /**
     * Constructeur de la classe Serrure avec nom
     * @param nom Le nom de la serrure.
     * @param monde Le monde dans lequel est la serrure
     * @throws NomDEntiteDejaUtiliseDansLeMondeException nom déjà utilisé 
     */

    public Serrure(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        super(nom,monde);
    }

    //Methodes
    /**
     * Methode implémentant la méthode abstraite du même nom, qui renvoie toujours false car une serrure n'est jamais deplacable
     * @return false car une serrure n'est jamais déplaçable
     */
    public boolean estDeplacable(){
        return false;
    }

    /**
     * Methode qui donne l'etat d'une serrure
     * @return l'etat de la serrure
     */
    public Etat getEtat(){
        return this.etat;
    }

    /**
     * Methode qui (ne) permet (pas) d'activer une serrure sans objet. En effet, il faut une clé pour l'activer donc cette methode lance une excpetion
     * @throws ActivationImpossibleException car une serrure n'est pas activable
     */
    public void activer() throws ActivationImpossibleException{
        throw new ActivationImpossibleException(String.format("La serreure n'est pas activable"));
    }

    /**
     * Methode qui permet d'activer une serrure
     * @param objet l'objet avec lequel on veut activer la serrre
     * @throws ActivationImpossibleAvecObjetException on essaie d'activer un objet qui n'est pas une clé
     */
    public void activerAvec(Objet objet) throws ActivationImpossibleAvecObjetException{
        
        if (!this.activableAvec(objet)){
            throw new ActivationImpossibleAvecObjetException(String.format("On ne peut pas activer la serrure avec %s . Il vous faut une clé",objet.getNom()));
        }
        switch (this.etat){
            case DEVERROUILLE:
                this.etat=Etat.VERROUILLE;
                break;
            case VERROUILLE:
                this.etat=Etat.DEVERROUILLE;
                break;
            }
    }

    /**
     * Methode qui permet de savoir si la serrure est activable aevc un certain objet ou non
     * @param objet l'objet avec lequel on veut activer la serrre
     * @return si la serrure est activable avec ou non
     */
    public boolean activableAvec(Objet objet){
        return objet.getClass().equals(Cle.class) && objet.getNom().equals(nom_cle);
    }

     /**
     * Methode qui permet de creer une clé pour cette serrure
     * @return la clé créée 
     * @throws NomDEntiteDejaUtiliseDansLeMondeException nom déjà utilisé 
     */
    public Cle creerCle() throws NomDEntiteDejaUtiliseDansLeMondeException{
        if (nom_cle==null){
            nom_cle=this.getMonde().genererNom("Cle");
            return new Cle(nom_cle,this.getMonde());
        }
        return null;
    }
}