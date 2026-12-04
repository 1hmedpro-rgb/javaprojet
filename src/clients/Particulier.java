package clients;

/**
 * Client particulier. Il a droit à 5 % de remise.
 */
public class Particulier extends Client{

    private boolean estAssurePlusUnAn;

    /**
     * Donne la remise d'un particulier.
     *
     * @return 0.05, soit 5 %
     */
    @Override
    public double calculerRemise(){
        return 0.05;
    }

    /**
     * Retourne les informations du client, puis s'il est assuré depuis plus d'un an.
     *
     * @return les informations du client, puis s'il est assuré depuis plus d'un an
     */
    @Override
    public String toString(){
        String res = super.toString();
        return res + " | Assuré depuis plus d'un an : " + (estAssurePlusUnAn ? "oui" : "non");
    }

    /**
     * Retourne true si le client est assuré depuis plus d'un an.
     *
     * @return true si le client est assuré depuis plus d'un an
     */
    public boolean isEstAssurePlusUnAn(){return estAssurePlusUnAn;}

    /**
     * Indique si le client est assuré depuis plus d'un an.
     *
     * @param estAssurePlusUnAn true si oui
     */
    public void setEstAssurePlusUnAn(boolean estAssurePlusUnAn){
        this.estAssurePlusUnAn = estAssurePlusUnAn;
    }

    /**
     * Crée un particulier par défaut, non assuré depuis plus d'un an.
     */
    public Particulier(){
        super();
        System.out.println("Constructeur par défaut Particulier appelé");
    }

    /**
     * Crée un particulier avec toutes ses informations.
     *
     * @param nom               le nom
     * @param prenom            le prénom
     * @param numeroPermis      le numéro de permis
     * @param telephone         le numéro de téléphone
     * @param anneeNaissance    l'année de naissance
     * @param estAssurePlusUnAn true s'il est assuré depuis plus d'un an
     */
    public Particulier(String nom, String prenom, String numeroPermis, String telephone, int anneeNaissance, boolean estAssurePlusUnAn) {
        super(nom, prenom, numeroPermis, telephone, anneeNaissance);
        this.estAssurePlusUnAn = estAssurePlusUnAn;
        System.out.println("Constructeur Particulier appelé");
    }
}
