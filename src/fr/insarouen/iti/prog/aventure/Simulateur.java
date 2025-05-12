package fr.insarouen.iti.prog.aventure;

// Les imports
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
import fr.insarouen.iti.prog.aventure.elements.Executable;

import java.util.Collection;
import java.util.Collections;
import java.util.Scanner;


/** 
 * Classe Simulateur 
 * Permet de simuler une partie de jeu
 */

public class Simulateur{
    /**les conditions de fin de la partie simulée */
    private Collection <ConditionDeFin> conditionsDeFin;
    /**le monde de la partie simulée */
    private Monde monde;
    /**l'etat de la partie en cours */
    private EtatDuJeu etatdujeu = EtatDuJeu.ENCOURS;
    /**le scanner pour lire les ordres */
    Scanner stdin = new Scanner(System.in);

    //Constructeur
    /**
     * Constructeur de la classe Simulateur.
     * 
     * @param monde Le monde qu'on simule
     * @param conditionsDeFin une collection regroupant les différentes conditions de fin 
     */
    public Simulateur(Monde monde, Collection<ConditionDeFin> conditionsDeFin){
        this.conditionsDeFin = conditionsDeFin;
        this.monde = monde;
    }

    //Méthodes 

    /**
     * Méthode permettant d'éxecuter un tour de jeu
     * @return L'etat du jeu à la fin du tour
     */
    public EtatDuJeu executerUnTour()  {
        for (Entite entite : monde.getEntites()) {
            if (entite instanceof JoueurHumain) {
                JoueurHumain joueur = (JoueurHumain)entite;
                System.out.println(String.format("%s\nVeuillez saisir un ordre", joueur.toString()));
                String ordre = this.stdin.nextLine();
                joueur.setOrdre(ordre);
            }
        }

        for (Executable exec : monde.getExecutables()){
            try{
                exec.executer();
            }
            catch (ITIAventureException ex){
                System.out.println(ex.toString());
            }
        }

        for (ConditionDeFin cdf : this.conditionsDeFin){
            this.etatdujeu = cdf.verifierCondition();
            if (this.etatdujeu != EtatDuJeu.ENCOURS) {
                System.out.println(this.etatdujeu);
                return this.etatdujeu;
            }
        }
        return this.etatdujeu;
    }

    /**
     * Méthode permettant d'éxecuter en boucle des tours de jeu jusqu'à ce que le jeu ne soit plus en cours, c'est-à-dire jusqu'à la fin du jeu 
     */

    public void executerJusquALaFin()  {
        while (etatdujeu.equals(EtatDuJeu.ENCOURS)){
            this.etatdujeu = this.executerUnTour();
            System.out.println(this.etatdujeu);
        }
    }

    /**
     * Méthode permettant d'accéder aux conditions de fin. Cette methode renvoie bien sur une unmodifiableCollection
     * @return Une collection non modifiables des conditions de fin du jeu 
     */

    private Collection<ConditionDeFin> getConditionsDeFin(){
        return Collections.unmodifiableCollection(this.conditionsDeFin);
    }

    public String toString() {
        return String.format("Simulateur(monde: %s,  conditionsDeFin: [%s])", this.monde,this.getConditionsDeFin());
    }
}

