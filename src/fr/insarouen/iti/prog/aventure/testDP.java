package fr.insarouen.iti.prog.aventure;

public  class testDP
{
    public testDP()
    {

    }

    public static void main (String[] args) throws Exception
    {
        EnregistreurSerialisation enr = new EnregistreurSerialisation("test.txt");
        LecteurDescription lect = new LecteurDescription("test.txt");

        Monde monde = new Monde("ROUEN");
        Piece piece = new Piece("INSA ROUEN", monde);
        PiedDeBiche pdb = new PiedDeBiche("pdb",monde);
        piece.deposer(pdb);
        Piece salledebain = new Piece("Salle de Bain",monde);
        PiedDeBiche pieddebiche = new PiedDeBiche("le pied", monde);
        salledebain.deposer(pieddebiche);
        JoueurHumain rayen = new JoueurHumain("Rayen",monde,500,50,salledebain,pieddebiche);
        ConditionDeFinVivantDansPiece cond = new ConditionDeFinVivantDansPiece(Etat.SUCCES, rayen, salledebain);
        Collection<ConditionDeFin> conds = new ArrayList<ConditionDeFin>();
        conds.add(cond);

        enr.enregistrer(monde,conds);
        System.out.println("Partie Enregistrée");
        System.out.println(monde.toString());

        Monde nouveaumonde = lect.getMonde();
        System.out.println("Partie Chargée");
        System.out.println(nouveaumonde.toString());
    }
} 