package fr.insarouen.iti.prog.aventure.conditions;

import fr.insarouen.iti.prog.aventure.EtatDuJeu;

import java.util.Arrays;
import java.util.List;

/**
 * Classe ConjonctionConditionDeFin : permet de terminer le jeu si toutes les conditions sont remplies.
 */
public class ConjonctionConditionDeFin extends ConditionDeFin {

    /** Liste des conditions de fin à vérifier */
    private final List<ConditionDeFin> conditions;

    /**
     * Constructeur de la classe ConjonctionConditionDeFin.
     *
     * @param etat L'état du jeu si toutes les conditions sont vérifiées
     * @param conditions La liste des conditions de fin à vérifier
     */
    public ConjonctionConditionDeFin(EtatDuJeu etat, ConditionDeFin... conditions) {
        super(etat);
        this.conditions = Arrays.asList(conditions);
    }

    /**
     * Vérifie si toutes les conditions de la liste sont vérifiées.
     *
     * @return l'état de jeu : si toutes les conditions sont vérifiées, retourne getEtatSiConditionVerifiee, sinon ENCOURS
     */
    @Override
    public EtatDuJeu verifierCondition() {
        for (ConditionDeFin condition : conditions) {
            if (condition.verifierCondition() != condition.getEtatSiConditionVerifiee()) {
                return EtatDuJeu.ENCOURS;
            }
        }
        return getEtatSiConditionVerifiee();
    }

    /**
     * Représentation textuelle de la conjonction de conditions.
     */
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.getClass().getSimpleName()).append("\n");
        sb.append("Etat: ").append(getEtatSiConditionVerifiee()).append("\n");
        sb.append("Conditions:\n");
        for (ConditionDeFin c : conditions) {
            sb.append(" - ").append(c.toString()).append("\n");
        }
        return sb.toString();
    }
}
