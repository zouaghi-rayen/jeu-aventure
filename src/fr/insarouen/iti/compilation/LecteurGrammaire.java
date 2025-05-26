package fr.insarouen.iti.compilation;

import fr.insarouen.iti.patronsConception.visiteur.Visiteur;
import fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait.*;
import fr.insarouen.iti.prog.aventure.data.Lecteur;
import fr.insarouen.iti.prog.aventure.*;
import fr.insarouen.iti.prog.aventure.elements.structure.*;
import fr.insarouen.iti.prog.aventure.elements.objets.*;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.*;
import fr.insarouen.iti.prog.aventure.elements.vivants.*;
import fr.insarouen.iti.prog.aventure.conditions.*;
import fr.insarouen.iti.compilation.analyseurs.*;
import fr.insarouen.iti.compilation.arbreSyntaxiqueAbstrait.*;
import java.util.*;

public class LecteurGrammaire implements Visiteur, Lecteur {

    private Monde monde;
    private Configuration config;
    private List<ConditionDeFin> conditions;
    private List<Affectation> affectations;
    private Map<String, Object> variables;

    public LecteurGrammaire(Configuration config) throws Throwable {
        this.config = config;
        this.variables = new HashMap<>();
        this.affectations = new ArrayList<>();
        this.conditions = new ArrayList<>();
        this.visiter(config);
    }

    public void visiter(Configuration config) throws Throwable {
        for (Affectation aff : config.getAffectations()) {
            aff.accepter(this);
        }
    }

    public void visiter(Affectation aff) throws Exception {
        String nomVariable = aff.getIdentifiant().getNom();
        if (variables.containsKey(nomVariable)) {
            throw new RuntimeException("Variable déjà définie : " + nomVariable);
        }
        AppelDeFonction appel = aff.getAppelDeFonction();
        Object resultat = visiter(appel);
        variables.put(nomVariable, resultat);
    }

    public Object visiter(AppelDeFonction appel) throws Exception {
        List<Object> params_evalues = new ArrayList<>();

        for (Parametre p : appel.getParametres()) {
            switch (p.getType()) {
                case "identifiant":
                    String nomIdentifiant = p.getIdentifiant().getNom();
                    if (!variables.containsKey(nomIdentifiant)) {
                        throw new RuntimeException("Variable non définie : " + nomIdentifiant);
                    }
                    params_evalues.add(variables.get(nomIdentifiant));
                    break;

                case "constante":
                    Constante c = p.getConstante();
                    switch (c.getType()) {
                        case "constante":
                            params_evalues.add(c.getConstante().replaceAll("\"", ""));
                            break;
                        case "naturel":
                            params_evalues.add(Integer.parseInt(c.getConstante()));
                            break;
                        case "etatdujeu":
                            params_evalues.add(EtatDuJeu.valueOf(c.getConstante()));
                            break;
                        default:
                            throw new RuntimeException("Type de constante inconnu : " + c.getType());
                    }
                    break;

                case "appeldefonction":
                    params_evalues.add(visiter(p.getAppelDeFonction()));
                    break;
                default:
                    throw new RuntimeException("Type de paramètre inconnu : " + p.getType());
            }
        }

        return this.creerObjet(appel.getFonction(), params_evalues);
    }


    private Object creerObjet(String fonction, List<Object> parametres) throws Exception {
        switch (fonction.toUpperCase()) {
            case "MONDE":
                return this.creerMonde((String) parametres.get(0));

            case "PIECE":
                return this.creerPiece((Monde) parametres.get(0), (String) parametres.get(1));

            case "PORTE":
                if (parametres.size() > 4) {
                    return this.creerPorteAvecSerrure((Monde) parametres.get(0), (String) parametres.get(1),
                            (Piece) parametres.get(2), (Piece) parametres.get(3), (Serrure) parametres.get(4));
                }
                else {
                    return this.creerPorte((Monde) parametres.get(0), (String) parametres.get(1),
                            (Piece) parametres.get(2), (Piece) parametres.get(3));
                }

            case "SERRURE":
                return this.creerSerrure((Monde) parametres.get(0));

            case "CLE":
                return this.creerCle((Porte) parametres.get(0), (Piece) parametres.get(1));

            case "HUMAIN":
                List<Objet> objets = new ArrayList<>();
                for (int i = 5; i < parametres.size(); i++) {
                    objets.add((Objet) parametres.get(i));
                }
                return this.creerHumain((Monde) parametres.get(0), (String) parametres.get(1), (int) parametres.get(2),
                        (int) parametres.get(3), (Piece) parametres.get(4), objets.toArray(new Objet[0]));

            case "MONSTRE":
                return this.creerMonstre((Monde) parametres.get(0), (String) parametres.get(1), (int) parametres.get(2),
                        (int) parametres.get(3), (Piece) parametres.get(4));

            case "PIEDDEBICHE":
                return this.creerPiedDeBiche((Monde) parametres.get(0), (String) parametres.get(1), (Piece) parametres.get(2));

            case "CDF_VIVANT_DANS_PIECE":
                return this.creerConditionDeFinVivantDansPiece((EtatDuJeu) parametres.get(0),
                        (Vivant) parametres.get(1), (Piece) parametres.get(2));

            case "CDF_VIVANT_MORT":
                return this.creerConditionDeFinVivantMort((EtatDuJeu) parametres.get(0), (Vivant) parametres.get(1));

            case "CDF_VIVANT_POSSEDE_OBJETS":
                List<Objet> objets2 = new ArrayList<>();
                for (int i = 2; i < parametres.size(); i++) {
                    objets2.add((Objet) parametres.get(i));
                }
                return this.creerConditionDeFinVivantPossedeObjets((EtatDuJeu) parametres.get(0), (Vivant) parametres.get(1),
                        objets2.toArray(new Objet[0]));

            case "CDF_VIVANT_DANS_PIECE_ET_POSSEDE_OBJETS":
                List<Objet> objets3 = new ArrayList<>();
                for (int i = 3; i < parametres.size(); i++) {
                    objets3.add((Objet) parametres.get(i));
                }
                return this.creerConditionDeFinVivantDansPieceEtPossedeObjets((EtatDuJeu) parametres.get(0),
                        (Vivant) parametres.get(1), (Piece) parametres.get(2), objets3.toArray(new Objet[0]));
            /*case "CONJONCTION_CDF":
                List<ConditionDeFin> cdfs = new ArrayList<>();
                for (int i = 1; i < parametres.size(); i++) {
                    cdfs.add((ConditionDeFin) parametres.get(i));
                }
                return creerConjonctionConditionDeFin((EtatDuJeu) parametres.get(0), cdfs.toArray(new ConditionDeFin[0]));*/
            default:
                throw new IllegalArgumentException("Fonction inconnue : " + fonction);
        }
    }

    //  Création des objets du monde

    private Monde creerMonde(String nom) throws NomDEntiteDejaUtiliseDansLeMondeException {
        this.monde = new Monde(nom);
        return this.monde;
    }

    private Piece creerPiece(Monde monde, String nom) throws NomDEntiteDejaUtiliseDansLeMondeException {
        return new Piece(nom, monde);
    }

    private Porte creerPorte(Monde monde, String nom, Piece p1, Piece p2)
            throws NomDEntiteDejaUtiliseDansLeMondeException {
        return new Porte(nom, monde, p1, p2);
    }

    private Porte creerPorteAvecSerrure(Monde monde, String nom, Piece p1, Piece p2, Serrure serrure)
            throws NomDEntiteDejaUtiliseDansLeMondeException {
        return new Porte(nom, monde, serrure, p1, p2);
    }

    private Serrure creerSerrure(Monde monde)
            throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException {
        return new Serrure(monde);
    }

    private Cle creerCle(Porte porte, Piece piece)
            throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException {
        Cle cle = porte.getSerrure().creerCle();
        piece.deposer(cle);
        return cle;
    }

    private JoueurHumain creerHumain(Monde monde, String nom, int force, int vie, Piece piece, Objet... objets)
            throws Exception {
        return new JoueurHumain(nom, monde, force, vie, piece, objets);
    }

    private Monstre creerMonstre(Monde monde, String nom, int force, int vie, Piece piece)
            throws NomDEntiteDejaUtiliseDansLeMondeException, VivantAbsentDeLaPieceException {
        return new Monstre(nom, monde, force, vie, piece);
    }

    private PiedDeBiche creerPiedDeBiche(Monde monde, String nom, Piece piece)
            throws NomDEntiteDejaUtiliseDansLeMondeException, EntiteDejaDansUnAutreMondeException {
        PiedDeBiche pdb = new PiedDeBiche(nom, monde);
        piece.deposer(pdb);
        return pdb;
    }

    // ----- Création des conditions de fin -----

    private ConditionDeFin creerConditionDeFinVivantDansPiece(EtatDuJeu etat, Vivant vivant, Piece piece) {
        ConditionDeFin condition = new ConditionDeFinVivantDansPiece(etat, vivant, piece);
        this.conditions.add(condition);
        return condition;
    }

    private ConditionDeFin creerConditionDeFinVivantDansPieceEtPossedeObjets(
            EtatDuJeu etat, Vivant vivant, Piece piece, Objet... objets) {
        ConditionDeFin condition = new ConditionDeFinVivantDansPieceEtPossedeObjets(etat, vivant, piece, objets);
        this.conditions.add(condition);
        return condition;
    }

    private ConditionDeFin creerConditionDeFinVivantMort(EtatDuJeu etat, Vivant vivant) {
        ConditionDeFin condition = new ConditionDeFinVivantMort(etat, vivant);
        this.conditions.add(condition);
        return condition;
    }

    private ConditionDeFin creerConditionDeFinVivantPossedeObjets(EtatDuJeu etat, Vivant vivant, Objet... objets) {
        ConditionDeFin condition = new ConditionDeFinVivantPossedeObjets(etat, vivant, objets);
        this.conditions.add(condition);
        return condition;
    }

    /*private ConjonctionConditionDeFin creerConjonctionConditionDeFin(
            EtatDuJeu etat, ConditionDeFin... conditions) {
        ConjonctionConditionDeFin conjonction = new ConjonctionConditionDeFin(etat, conditions);
        this.conditions.add(conjonction);
        return conjonction;
    }*/

    //  Accesseurs

    @Override
    public Monde getMonde() {
        return this.monde;
    }

    @Override
    public Collection<ConditionDeFin> getConditionsDeFin() {
        return this.conditions;
    }
}
