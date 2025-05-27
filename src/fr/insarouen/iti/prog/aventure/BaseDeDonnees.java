/**
 * Classe représentant une base de données à laquelle on peut se connecter,
 * exécuter des requêtes SQL préparées et fermer la connexion.
 * 
 * Elle utilise JDBC pour établir la connexion et manipuler les objets de connexion
 * et de requêtes préparées.
 */

package fr.insarouen.iti.prog.aventure;

import java.sql.*;

/**
 * Classe gérant la connexion à une base de données avec JDBC.
 */
public class BaseDeDonnees {

    /** URL de connexion à la base de données */
    private String url;

    /** Nom d'utilisateur pour se connecter à la base */
    private String utilisateur;

    /** Mot de passe associé à l'utilisateur */
    private String motDePasse;

    /** Objet représentant la connexion JDBC */
    private Connection connexion;

    /** Requête SQL préparée associée à cette base de données */
    private PreparedStatement pst;

    // Constructeur

    /**
     * Constructeur de la classe BaseDeDonnees.
     * Initialise la connexion à partir des informations fournies.
     * 
     * @param url URL JDBC de la base de données (dans notre cas c'est : jdbc:postgresql://iti-pg.insa-rouen.fr:5432/grtt9)
     * @param utilisateur Nom d'utilisateur pour la connexion
     * @param motDePasse Mot de passe de l'utilisateur
     * @throws SQLException si une erreur survient lors de l'ouverture de la connexion
     */
    public BaseDeDonnees(String url, String utilisateur, String motDePasse) throws SQLException {
        this.url = url;
        this.utilisateur = utilisateur;
        this.motDePasse = motDePasse;
        this.connexion = DriverManager.getConnection(url, utilisateur, motDePasse);
    }

    // Méthodes

    /**
     * Prépare une requête SQL à exécuter.
     * 
     * @param query La requête SQL à préparer
     * @throws SQLException si une erreur survient lors de la préparation de la requête
     */
    public void prepareQuery(String query) throws SQLException {
        this.pst = this.connexion.prepareStatement(query);
    }

    /**
     * Ferme la connexion à la base de données ainsi que la requête préparée.
     * 
     * @throws SQLException si une erreur survient lors de la fermeture
     */
    public void closeBaseDeDonnees() throws SQLException {
        this.pst.close();
        this.connexion.close();
    }

    /**
     * Retourne l'URL de la base de données.
     * 
     * @return L'URL JDBC utilisée pour la connexion
     */
    public String getUrl() {
        return this.url;
    }

    /**
     * Retourne le nom d'utilisateur utilisé pour la connexion.
     * 
     * @return Le nom d'utilisateur
     */
    public String getUtilisateur() {
        return this.utilisateur;
    }

    /**
     * Retourne le mot de passe utilisé pour la connexion.
     * 
     * @return Le mot de passe
     */
    public String getMotDePasse() {
        return this.motDePasse;
    }

    /**
     * Retourne la connexion JDBC active.
     * 
     * @return L'objet de connexion
     */
    public Connection getConnexion() {
        return this.connexion;
    }

    /**
     * Retourne la requête SQL préparée.
     * 
     * @return L'objet PreparedStatement
     */
    public PreparedStatement getPst() {
        return this.pst;
    }

    /**
     * Définit une nouvelle requête préparée à utiliser avec la connexion.
     * 
     * @param pst La nouvelle requête préparée
     */
    public void setPst(PreparedStatement pst) {
        this.pst = pst;
    }
}
