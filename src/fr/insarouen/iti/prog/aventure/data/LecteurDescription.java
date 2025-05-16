package fr.insarouen.iti.prog.aventure.data;

//imports
import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.structure.Porte;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Serrure;
import fr.insarouen.iti.prog.aventure.elements.objets.serrurerie.Cle;
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFinVivantDansPiece;
import fr.insarouen.iti.prog.aventure.conditions.ConditionDeFin;
import fr.insarouen.iti.prog.aventure.EtatDuJeu;
import fr.insarouen.iti.prog.aventure.AbstractFactory;
import fr.insarouen.iti.prog.aventure.ITIAventureFactory;
import fr.insarouen.iti.prog.aventure.spaceopera.ITISpaceOperaFactory;
import java.util.Scanner;
import java.io.Reader;
import java.io.IOException;
import java.util.Collection;
import java.util.ArrayList;

//Les exceptions
import fr.insarouen.iti.prog.aventure.NomDEntiteDejaUtiliseDansLeMondeException;

/**
 * Classe Lecteur Description, qui implemente l'interface Lecteur et qui permet de lire le fichier de description d'une partie et de la créer
 */
public class LecteurDescription implements Lecteur{
    /**Le monde qu'on veut créer */
    private Monde monde;
    /** Les conditions de fin de la partie qu'on veut recréer */
    private Collection<ConditionDeFin> conditions = new ArrayList<>();
    
    //Constructeur
    /**
     * Constructeur de la classe LecteurDescription.
     * @throws NomDEntiteDejaUtiliseDansLeMondeException lorsqu'on essaie de creer un joueur dont le nom est déjà pris 
     * @throws IOException si pb d'entrée sortie
     * @param reader Le Reader qui contient les informations de la partie à créer
     */
    public LecteurDescription(Reader reader) throws NomDEntiteDejaUtiliseDansLeMondeException, IOException,Exception{
        Scanner scanner=new Scanner(reader);

        String nomDuJeu = scanner.next();

        if (!(nomDuJeu.equals("ITISpaceOpera") || nomDuJeu.equals("ITIAventure")))
        {
            scanner.close();
            throw new Exception("Doit etre soit ITIAventure ou ITISpaceOpera");
        }
        
        AbstractFactory af = null;

        switch (nomDuJeu)
        {
            case "ITISpaceOpera" :
                af = new ITISpaceOperaFactory();
                break;
            case "ITIAventure" :
                af = new ITIAventureFactory();
        }
        scanner.nextLine();
        if(af != null)
        {
            if (!scanner.next().equals("Monde"))
            {
                System.out.println("Doit etre monde");
                scanner.close();
            }

            this.monde = af.creerMonde(scanner.next());

            scanner.nextLine();
            while (scanner.hasNextLine()){
                String premier_mot=scanner.next();
                switch (premier_mot){
                    case "Piece":
                        af.creerPiece(scanner.next(), monde);

                        break;
                        
                    case "PorteSerrure":
                        Serrure serrure = af.creerSerrure(monde);
                        this.creerPorteSerrure(scanner.next(),monde, serrure, (Piece)this.monde.getEntite(scanner.next()), (Piece)this.monde.getEntite(scanner.next()));
                        break;

                    case "Porte":
                        af.creerPorte(scanner.next(),monde, (Piece)this.monde.getEntite(scanner.next()), (Piece)this.monde.getEntite(scanner.next()));
                        break;

                    case "Cle":
                        Cle cle =af.creerCle((Porte)this.monde.getEntite(scanner.next()));
                        ((Piece)this.monde.getEntite(scanner.next())).deposer(cle);
                        break;

                    case "Monstre":
                        af.creerMonstre(scanner.next(), monde, scanner.nextInt(), scanner.nextInt(), (Piece)this.monde.getEntite(scanner.next()));
                        break;

                    case "JoueurHumain":
                        this.creerJoueurHumain(scanner.next(), monde, scanner.nextInt(), scanner.nextInt(), (Piece)this.monde.getEntite(scanner.next()));
                        break;

                    case "ConditionDeFinVivantDansPiece":
                        this.creerConditionDeFinVivantDansPiece(scanner, monde);
                        break;

                    default :
                        System.out.println(String.format("Mot cle inconnu : %s", premier_mot));
                }
                //String ligne=scanner.nextLine();
            }
        }

        /*
        if (!scanner.next().equals("Monde"))
        {
            System.out.println("Doit etre monde");
            scanner.close();
        }

        this.monde = af.creerMonde(scanner.next());

        scanner.nextLine();
        while (scanner.hasNextLine()){
            String premier_mot=scanner.next();
            switch (premier_mot){
                case "Piece":
                    af.creerPiece(scanner.next(), monde);

                    break;
                case "PorteSerrure":
                    Serrure serrure = af.creerSerrure(monde);
                    this.creerPorteSerrure(scanner.next(),monde, serrure, (Piece)this.monde.getEntite(scanner.next()), (Piece)this.monde.getEntite(scanner.next()));
                    break;
                case "Porte":
                    af.creerPorte(scanner.next(),monde, (Piece)this.monde.getEntite(scanner.next()), (Piece)this.monde.getEntite(scanner.next()));
                    break;
                case "Cle":
                    Cle cle =af.creerCle((Porte)this.monde.getEntite(scanner.next()));
                    ((Piece)this.monde.getEntite(scanner.next())).deposer(cle);
                    break;
                case "JoueurHumain":
                    af.creerMonstre(scanner.next(), monde, scanner.nextInt(), scanner.nextInt(), (Piece)this.monde.getEntite(scanner.next()));
                    break;
                case "ConditionDeFinVivantDansPiece":
                    this.creerConditionDeFinVivantDansPiece(scanner, monde);
                    break;
                default :
                    System.out.println(String.format("Mot cle inconnu : %s", premier_mot));
            }
            //String ligne=scanner.nextLine();
        }*/
    scanner.close();
    }

    //Méthodes

    /**
     * Méthode qui permet d'obtenr le monde de la partie créée
     * @return Le monde créé par la lecture de la description
     */
    public Monde getMonde(){
        return this.monde;
    }
    
    /**
     * Méthode qui permet d'obtenr les conditions de fin de la partie créée
     * @return les conditions de fin créées par la lecture de la description
     */
    public Collection<ConditionDeFin> getConditionsDeFin(){
        return this.conditions;
    }

    /**
     * Méthode qui permet de créer une porte
     * @param nom Le nom de la porte
     * @param monde Le monde dans lequel elle se trouve
     * @param pieceA La première piece
     * @param pieceB La piece reliée à la première
     * @throws NomDEntiteDejaUtiliseDansLeMondeException lorsqu'on essaie de creer un joueur dont le nom est déjà pris 
     */
    private void creerPorte(String nom,Monde monde, Piece pieceA, Piece pieceB) throws NomDEntiteDejaUtiliseDansLeMondeException{
        new Porte(nom,monde,  pieceA, pieceB);
    }

    /**
     * Méthode qui permet de créer une porte ayant une serrure
     * @param nom Le nom de la porte
     * @param monde Le monde dans lequel elle se trouve
     * @param pieceA La première piece
     * @param pieceB La piece reliée à la première
     * @param serrure la serrure qui ferme la porte 
     * @throws NomDEntiteDejaUtiliseDansLeMondeException lorsqu'on essaie de creer un joueur dont le nom est déjà pris 
     */
    private void creerPorteSerrure(String nom,Monde monde, Serrure serrure, Piece pieceA, Piece pieceB) throws NomDEntiteDejaUtiliseDansLeMondeException{
        new Porte(nom,monde, serrure,pieceA,pieceB);
    }
    
    /**
     * Méthode qui permet de créer une pièce
     * @param nom Le nom de la pièce
     * @param monde Le monde dans lequel elle se trouve
     * @throws NomDEntiteDejaUtiliseDansLeMondeException lorsqu'on essaie de creer un joueur dont le nom est déjà pris 
     */
    private void creerPiece(String nom, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException{
        new Piece(nom,monde);
    }

    /**
     * Méthode qui permet de créer un joueur humain
     * @param nom Le nom du joueur
     * @param monde Le monde dans lequel il se trouve
     * @param pointsVie Ses points de vie
     * @param pointsForce Ses points de force
     * @param piece La piece dans laquelle il se trouve
     * @param objets La collcetion des objets qu'il possède. Peut être vide
     * @throws NomDEntiteDejaUtiliseDansLeMondeException lorsqu'on essaie de creer un joueur dont le nom est déjà pris 
     */
    private void creerJoueurHumain(String nom, Monde monde, int pointsVie, int pointsForce, Piece piece, Objet... objets) throws NomDEntiteDejaUtiliseDansLeMondeException{
        new JoueurHumain(nom, monde, pointsVie, pointsForce, piece, objets);
    }

    /**
     * Méthode qui permet de créer la condition de fin. Nous n'avons codé que VivantDansPiece
     * @param s Le scanner contenant les infos 
     * @param monde Le monde sur lequel on veut appliquer ces conditions
     * @throws NomDEntiteDejaUtiliseDansLeMondeException lorsque le nom est déjà pris 
     */
    private void creerConditionDeFinVivantDansPiece(Scanner s, Monde monde) throws NomDEntiteDejaUtiliseDansLeMondeException {
        String etat_str = s.next();
        EtatDuJeu etat;
        if (etat_str.equals("SUCCES")) {
            etat = EtatDuJeu.SUCCES;
        } else {
            etat = EtatDuJeu.ECHEC;
        }
        Vivant vivant = (Vivant) monde.getEntite(s.next().replaceAll("\"", ""));
        Piece piece = (Piece) monde.getEntite(s.next().replaceAll("\"", ""));
        this.conditions.add(new ConditionDeFinVivantDansPiece(etat, vivant, piece));
    }
}   
