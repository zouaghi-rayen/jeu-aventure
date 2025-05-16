package fr.insarouen.iti.prog.aventure;
import java.sql.SQLException;
<<<<<<< HEAD
=======
import fr.insarouen.iti.prog.aventure.elements.vivants.JoueurHumain;
>>>>>>> 4066d3aa33718a4849389782af28c4598e3dcce7
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;

public class testBD{
    private BaseDeDonnees BD;
    public testBD(BaseDeDonnees BD){
        this.BD = BD;
    }
<<<<<<< HEAD
    public static void main(String[] args) throws Exception{
=======


    public static void main(String[] args) throws Exception{

>>>>>>> 4066d3aa33718a4849389782af28c4598e3dcce7
        EnregistreurBaseDeDonnees enr = new EnregistreurBaseDeDonnees("jdbc:postgresql://iti-pg.insa-rouen.fr:5432/grtt9","grtt9","grtt9");
        LecteurBaseDeDonnees lbd = new LecteurBaseDeDonnees("jdbc:postgresql://iti-pg.insa-rouen.fr:5432/grtt9","grtt9","grtt9");

        Monde monde = new Monde("ROUEN");
<<<<<<< HEAD
        enr.ecrireDansLaBDD(monde,true,false);
        Piece piece = new Piece("INSA ROUEN", monde);
        enr.ecrireDansLaBDD(piece, true , false);
        PiedDeBiche pdb = new PiedDeBiche("pdb",monde);
        piece.deposer(pdb);
        enr.ecrireDansLaBDD(pdb,true,false);
        enr.ecrireDansLaBDD(pdb, false, true);
=======
        Piece salledebain = new Piece("Salle de Bain",monde);
        PiedDeBiche pieddebiche = new PiedDeBiche("le pied", monde);
        salledebain.deposer(pieddebiche);
        JoueurHumain rayen = new JoueurHumain("Rayen",monde,500,50,salledebain,pieddebiche);
        enr.enregistrerPartie(monde);
        System.out.println("Partie Enregistrée");
        System.out.println(monde.toString());

        Monde nouveaumonde = lbd.getMonde();
        System.out.println("Partie Chargée");
        System.out.println(nouveaumonde.toString());

>>>>>>> 4066d3aa33718a4849389782af28c4598e3dcce7
    }
}