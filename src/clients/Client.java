package clients;

/**
 * Client de l'agence de location.
 * Deux clients sont égaux s'ils ont le même numéro de permis.
 */
public class Client {

    /** Nom du client. */
    protected String nom;
    /** Prénom du client. */
    protected String prenom;
    private String numeroPermis;
    /** Numéro de téléphone du client. */
    protected String telephone;
    /** Année de naissance du client. */
    protected int anneeNaissance;
    private static int compteurClients;

    /**
     * Retourne le nom du client.
     *
     * @return le nom du client
     */
    public String getNom() {return nom;}

    /**
     * Retourne le prénom du client.
     *
     * @return le prénom du client
     */
    public String getPrenom() {return prenom;}

    /**
     * Retourne le numéro de permis du client.
     *
     * @return le numéro de permis du client
     */
    public String getNumeroPermis() {return numeroPermis;}

    /**
     * Retourne le numéro de téléphone du client.
     *
     * @return le numéro de téléphone du client
     */
    public String getTelephone() {return telephone;}

    /**
     * Retourne l'année de naissance du client.
     *
     * @return l'année de naissance du client
     */
    public int getAnneeNaissance() {return anneeNaissance;}

    /**
     * Retourne le nombre de clients créés depuis le lancement du programme.
     *
     * @return le nombre de clients créés depuis le lancement du programme
     */
    public static int getCompteurClients() {return compteurClients;}

    /**
     * Change le nom.
     *
     * @param nom le nouveau nom
     */
    public void setNom(String nom) {
        this.nom = nom;
    }

    /**
     * Change le prénom.
     *
     * @param prenom le nouveau prénom
     */
    public void setPrenom(String prenom) {
        this.prenom = prenom;
    }

    /**
     * Change le numéro de téléphone.
     *
     * @param telephone le nouveau numéro de téléphone
     */
    public void setTelephone(String telephone) {
        this.telephone = telephone;
    }

    /**
     * Change l'année de naissance.
     *
     * @param anneeNaissance la nouvelle année de naissance
     */
    public void setAnneeNaissance(int anneeNaissance) {
        this.anneeNaissance = anneeNaissance;
    }

    /**
     * Crée un client par défaut : textes à "N/A" et année de naissance 2000.
     */
    public Client(){
        this.nom = "N/A";
        this.prenom = "N/A";
        this.telephone = "N/A";
        this.numeroPermis = "N/A";
        this.anneeNaissance = 2000;
        compteurClients ++;
        System.out.println("Constructeur par défaut Client");
    }

    /**
     * Crée un client avec toutes ses informations.
     *
     * @param nom            le nom
     * @param prenom         le prénom
     * @param numeroPermis   le numéro de permis
     * @param telephone      le numéro de téléphone
     * @param anneeNaissance l'année de naissance
     */
    public Client(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance){
        this.nom = nom;
        this.prenom = prenom;
        this.numeroPermis = numeroPermis;
        this.telephone = telephone;
        this.anneeNaissance = anneeNaissance;
        compteurClients ++;
        System.out.println("--- Constructeur d'initialisation Client ---");
    }

    /**
     * Crée une copie d'un client.
     * Si c est null, le client reçoit les valeurs par défaut.
     *
     * @param c le client à copier
     */
    public Client(Client c){
        if (c == null) {
            System.out.println("Erreur : client à copier inexistant, valeurs par défaut utilisées");
            this.nom = "N/A";
            this.prenom = "N/A";
            this.numeroPermis = "N/A";
            this.telephone = "N/A";
            this.anneeNaissance = 2000;
        } else {
            this.nom = c.nom;
            this.prenom = c.prenom;
            this.numeroPermis = c.numeroPermis;
            this.telephone = c.telephone;
            this.anneeNaissance = c.anneeNaissance;
        }
        compteurClients ++;
        System.out.println("Constructeur de copie Client");
    }

    /**
     * Calcule l'âge du client.
     *
     * @param anneeCourante l'année en cours
     * @return l'âge en années
     */
    public int calculerAge(int anneeCourante){
        int age = anneeCourante - anneeNaissance;
        return age;
    }

    /**
     * Donne la remise appliquée au montant d'un contrat.
     * Un client simple n'a pas de remise.
     *
     * @return 0.0
     */
    public double calculerRemise(){
        return 0.0;
    }

    /**
     * Retourne les informations du client sur une ligne.
     *
     * @return les informations du client sur une ligne
     */
    @Override
    public String toString() {
        return String.format("Nom : %s | Prénom : %s | Numéro de permis : %s | Numéro de téléphone : %s | Année de naissance : %d",
                nom, prenom, numeroPermis, telephone, anneeNaissance);
    }

    /**
     * Compare deux clients par leur numéro de permis.
     *
     * @param obj l'objet à comparer
     * @return true si les deux clients ont le même numéro de permis
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (obj == null || getClass() != obj.getClass()) return false;
        Client autre = (Client) obj;
        return this.numeroPermis.equals(autre.numeroPermis);
    }

    /**
     * Retourne le code de hachage, calculé à partir du numéro de permis.
     *
     * @return le code de hachage, calculé à partir du numéro de permis
     */
    @Override
    public int hashCode(){
        return numeroPermis.hashCode();
    }
}
