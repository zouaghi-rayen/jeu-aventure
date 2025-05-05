package fr.insarouen.iti.prog.aventure.elements.objets.serrurerie;

// les imports
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.Etat;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;


//exception
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;
import fr.insarouen.iti.prog.aventure.EntiteDejaDansUnAutreMondeException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleException;
import fr.insarouen.iti.prog.aventure.elements.ActivationImpossibleAvecObjetException;

public class Serrure extends Objet{

private String nom_cle;
private Etat etat=Etat.VERROUILLE;

public boolean estDeplacable(){
    return false;
}
public Serrure(Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException,EntiteDejaDansUnAutreMondeException{
    super(monde.genererNom("Serrure"),monde);
}

public Serrure(Monde monde, String nom) throws NomDEntiteDejaUtiliseDansLeMondeException,EntiteDejaDansUnAutreMondeException{
    super(nom,monde);
}

public Etat getEtat(){
    return this.etat;
}

public void activer() throws ActivationImpossibleException{
    throw new ActivationImpossibleException(String.format("La serreure n'est pas activable"));
}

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

public boolean activableAvec(Objet objet){
    return objet.getClass().equals(Cle.class) && objet.getNom().equals(nom_cle);
}

public Cle creerCle() throws NomDEntiteDejaUtiliseDansLeMondeException,EntiteDejaDansUnAutreMondeException{
    if (nom_cle==null){
        nom_cle=this.getMonde().genererNom("Cle");
        return new Cle(nom_cle,this.getMonde());
    }
    return null;
}
}