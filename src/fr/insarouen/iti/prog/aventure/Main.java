package fr.insarouen.iti.prog.aventure;

import fr.insarouen.iti.prog.aventure.Monde;
import fr.insarouen.iti.prog.aventure.elements.Entite;
import fr.insarouen.iti.prog.aventure.elements.objets.Objet;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;
import fr.insarouen.iti.prog.aventure.elements.structure.ElementStructurel;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.vivants.Vivant;
import fr.insarouen.iti.prog.aventure.*;
import fr.insarouen.iti.prog.aventure.elements.structure.ObjetAbsentDeLaPieceException;
import fr.insarouen.iti.prog.aventure.elements.objets.ObjetNonDeplacableException;
import fr.insarouen.iti.prog.aventure.elements.vivants.ObjetNonPossedeParLeVivantException;




public class Main{
    public static void main(String[] args ) throws ITIAventureException {
        /*
        String nom = "Pierre";
        Monde monde = new Monde("Terre"); 
        Monde monde_meilleur = new Monde("Mars");

        Entite entite = new Entite(nom, monde){};
        //System.out.println(entite.toString());
        Entite entite2 = new Entite("Nathan", monde_meilleur){};
        //Test des exceptions liées aux Objets dans les pièces 
        Piece cafet = new Piece("cafet",monde);
        PiedDeBiche pdb2 = new PiedDeBiche ("pdb2",monde);
        Objet objet = new Objet("Patate", monde){
            public boolean estDeplacable() {
                return false;
            }
        };        
        cafet.deposer(pdb2);
        System.out.println("---Test Piece Objet déplaçable et dans la pièce ---");
        try {
            System.out.println(cafet);
            cafet.retirer(pdb2);
            System.out.println(cafet);
        }
        catch ( ObjetNonDeplacableException ex){
            ex.printStackTrace();
        }
        cafet.deposer(objet);
        System.out.println(cafet);

	    System.out.println("--- Test Piece ObjetNonDeplacableException ---");
	    try {
	    cafet.retirer("Patate");
	    } 
        catch(ObjetNonDeplacableException ex) {
	        ex.printStackTrace();
	    }
	    System.out.println(cafet);
        System.out.println("--- Test1 NomDentiteDeJeuDejaUtiliseDansLeMondeException");
        try {
            Entite Rayen = new Entite("Rayen",monde_meilleur){};
            System.out.println("Entite"+Rayen);
            new Entite("Nathan",monde_meilleur){};
        }
        catch (NomDEntiteDejaUtiliseDansLeMondeException ex){
            ex.printStackTrace();
        }

        System.out.println("--- Test2 EntiteDejaUtiliseeDansUnAutreMondeException");
        try {
            monde_meilleur.ajouter(entite);
            //Entite entite3 = new Entite("Micheline", monde){};
        }
        catch (EntiteDejaDansUnAutreMondeException ex){
            ex.printStackTrace();
        }
        //System.out.println(entite.equals(entite2));
        
        //System.out.println(monde.toString());

        //System.out.println("tout va bien");

        PiedDeBiche pdb = new PiedDeBiche("PdB", monde);
        ElementStructurel porte = new ElementStructurel("Porte", monde){};
        //System.out.println(monde.toString());
        //System.out.println(pdb.toString());
        //System.out.println(objet.toString());

        Piece chambre = new Piece("Chambre", monde);
        chambre.deposer(pdb);
        chambre.deposer(objet);
        //System.out.println(chambre.contientObjet(objet));
        //System.out.println(chambre.contientObjet(objet.getNom()));
        //System.out.println(chambre.toString());
        chambre.retirer("PdB");
        //System.out.println(chambre.toString());
        //chambre.deposer(pdb);


        //chambre.retirer(pdb);
        //System.out.println(chambre.toString());

        Vivant yvan = new Vivant("Yvan", monde, 10, 5, chambre, objet);
        //System.out.println(yvan.toString());
        //yvan.prendre(pdb);
        System.out.println("avant");
        System.out.println(yvan.toString());


        System.out.println("--- Test3 ObjetNonPresentDansLaPiece");
        try {
            yvan.prendre(pdb);
        }
        catch (ObjetAbsentDeLaPieceException ex){
            ex.printStackTrace();
        }

        System.out.println("--- Test4 ObjetNonPossedeParLeVivant");
        try {
            yvan.deposer(pdb);
        }
        catch (ObjetNonPossedeParLeVivantException ex){
            ex.printStackTrace();
        }
       
        
        System.out.println(yvan.toString());
        System.out.println(chambre.toString());
        //System.out.println(yvan.toString());

        //test getObjet et possede OK
        System.out.println(yvan.possede(objet));
        System.out.println(yvan.possede(pdb));

        System.out.println(chambre.toString());

        chambre.entrer(yvan);
        System.out.println(chambre.toString());
        //System.out.println(chambre.contientVivant(yvan));
        chambre.sortir(yvan);
        System.out.println(chambre.toString());
        System.out.println(yvan.toString());
        */
    }
}



