package fr.insarouen.iti.prog.aventure;
import java.sql.SQLException;
import fr.insarouen.iti.prog.aventure.elements.structure.Piece;
import fr.insarouen.iti.prog.aventure.elements.objets.PiedDeBiche;

public class testBD{
    private BaseDeDonnees BD;
    public testBD(BaseDeDonnees BD){
        this.BD = BD;
    }
    public static void main(String[] args) throws Exception{
        EnregistreurBaseDeDonnees enr = new EnregistreurBaseDeDonnees("jdbc:postgresql://iti-pg.insa-rouen.fr:5432/grtt9","grtt9","grtt9");
        Monde monde = new Monde("ROUEN");
        enr.ecrireDansLaBDD(monde,true,false);
        Piece piece = new Piece("INSA ROUEN", monde);
        enr.ecrireDansLaBDD(piece, true , false);
        PiedDeBiche pdb = new PiedDeBiche("pdb",monde);
        piece.deposer(pdb);
        enr.ecrireDansLaBDD(pdb,true,false);
        enr.ecrireDansLaBDD(pdb, false, true);
    }
}