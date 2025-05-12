package fr.insarouen.iti.prog.aventure;
import java.sql.SQLException;

public class testBD{
    private BaseDeDonnees BD;
    public testBD(BaseDeDonnees BD){
        this.BD = BD;
    }
    public static void main(String[] args) throws SQLException{
        EnregistreurBaseDeDonnees enr = new EnregistreurBaseDeDonnees("jdbc:postgresql://iti-pg.insa-rouen.fr:5432/grtt9","grtt9","grtt9");
        Monde monde = new Monde("ROUEN");
        enr.ecrireDansLaBDD(monde);
    }
}